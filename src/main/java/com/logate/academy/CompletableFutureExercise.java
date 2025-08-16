package com.logate.academy;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executors;

public class CompletableFutureExercise
{
    public static void main(String[] args)
    {
        System.out.println("Main thread" + Thread.currentThread().getName());

        var executor = Executors.newFixedThreadPool(3);

        CompletableFuture<String> profileFuture = CompletableFuture.supplyAsync(() ->
        {
            try
            {
                Thread.sleep(1000);
            } catch (InterruptedException e)
            {
                throw new RuntimeException(e);
            }

            System.out.println("Profile loaded " + Thread.currentThread().getName());

            return "Profile";
        }, executor);

        CompletableFuture<String> transactionsFuture = CompletableFuture.supplyAsync(() ->
        {
            try
            {
                Thread.sleep(5000);
            } catch (InterruptedException e)
            {
                throw new RuntimeException(e);
            }

            System.out.println("Transactions loaded " + Thread.currentThread().getName());

            return "Transactions";
        }, executor);

        CompletableFuture<String> summaryFuture = profileFuture.thenCombine(transactionsFuture, (profile, transactions) ->
        {
            System.out.println("Profile + Transactions completed on thread " + Thread.currentThread().getName());

            return profile + ": has transactions" + transactions;
        });

        CompletableFuture<Void> emailFuture = summaryFuture.thenAccept(summary ->
        {
            System.out.println("Sending email..." + Thread.currentThread().getName());
            sendEmailSummary(summary);
        });


        emailFuture.join();
        executor.shutdown();
    }

    private static void sendEmailSummary(String summary)
    {
        try
        {
            Thread.sleep(2000);
        } catch (InterruptedException e)
        {
            throw new RuntimeException(e);
        }
    }
}
