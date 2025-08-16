package com.logate.academy;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class VirtualThreadDemo
{
    public static void main(String[] args) throws InterruptedException
    {
      int taskCount = 10000;

        ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor();

        for (int i = 0; i < taskCount; i++)
        {
            executor.execute(() ->{
                try
                {
                    Thread.sleep(500);
                } catch (InterruptedException e)
                {
                    throw new RuntimeException(e);
                }

                System.out.println("Task " + Thread.currentThread() + " is running");
            });
        }


        executor.shutdown();

        executor.awaitTermination(5, TimeUnit.SECONDS );

        System.out.println("Main finished");


//        try (var scope = new StructuredTaskScope.ShutdownOnSuccess<String>())
//        {
//            Future<String> future1 = scope.fork(() -> "Get from server 1");
//            Future<String> future2 = scope.fork(() -> "Get from server 2");
//
//            scope.join();
//
//            String result = scope.result(e -> new RuntimeException());
//
//            System.out.println("Result: " + result );
//        }

    }
}
