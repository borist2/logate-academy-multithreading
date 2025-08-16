package com.logate.academy;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;

public class VirtualThreadsExercise
{
    public static void main(String[] args)
    {
        ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor();


        AtomicInteger i = new AtomicInteger(0);
        Runnable task =  () -> {
            var taskId = i.incrementAndGet();

            Thread thread = Thread.currentThread();
            System.out.println(thread + " is executing task " + taskId);

            try
            {
                Thread.sleep(500);
            } catch (InterruptedException e)
            {
                System.err.println(thread + " is interrupted");
            }

            System.out.println( thread + " finished executing task" + taskId);
        };

        for  (int j = 0; j < 10; j++)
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
