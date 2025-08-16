package com.logate.academy;

import java.util.concurrent.Callable;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class CompletableFutureDemo
{
    public static void main(String[] args)
    {

        Callable<Integer> taskA = () ->
        {
            Thread.sleep(1000);

            System.out.println("Task A completed on thread " + Thread.currentThread().getName());

            return 10;
        };

        Callable<Integer> taskB = () ->
        {
            Thread.sleep(2000);

            System.out.println("Task B completed on thread " + Thread.currentThread().getName());

            return 20;
        };

        ExecutorService executor = Executors.newFixedThreadPool(2);

        CompletableFuture<Integer> futureA = CompletableFuture.supplyAsync(() ->
        {
            try
            {
                return taskA.call();
            } catch (Exception e)
            {
                throw new RuntimeException(e);
            }
        }, executor);


        CompletableFuture<Integer> futureB = CompletableFuture.supplyAsync(() ->
        {
            try
            {
                return taskB.call();
            } catch (Exception e)
            {
                throw new RuntimeException(e);
            }
        }, executor);

        CompletableFuture<Integer> taskC = futureA.thenCombine(futureB, (a, b) ->
        {
            System.out.println("Task A + Task B completed on thread " + Thread.currentThread().getName());
            return a + b;
        });

        taskC.thenAccept(c -> System.out.println("Result: " + c));

        executor.shutdown();
    }
}
