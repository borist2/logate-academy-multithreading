package com.logate.academy;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;

public class ExecutorDemo
{
    public static void main(String[] args)
    {
        ExecutorService executor = Executors.newFixedThreadPool(2);


        Runnable task =  () -> {
          String threadName = Thread.currentThread().getName();
          System.out.println(threadName + " is executing task");

            try
            {
                Thread.sleep(500);
            } catch (InterruptedException e)
            {
                System.err.println(threadName + " is interrupted");
            }

            System.out.println( threadName + " finished executing task");
        };

        for  (int i = 0; i < 10; i++)
        {
            executor.submit(task);
        }

        executor.shutdown();

        System.out.println("Main finished");

        try
        {
            executor.awaitTermination(10, java.util.concurrent.TimeUnit.SECONDS);
        } catch (InterruptedException e)
        {
           System.err.println("Executor shutdown was interrupted");
        }

        System.out.println("All threads finished.");
    }
}
