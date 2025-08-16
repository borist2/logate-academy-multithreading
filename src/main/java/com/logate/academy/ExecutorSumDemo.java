package com.logate.academy;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class ExecutorSumDemo
{
    public static void main(String[] args)
    {
        ExecutorService executor = Executors.newFixedThreadPool(1);

        Callable<Integer> task = () -> {
          int sum = 0;
          for (int i = 0; i < 100; i++) {
              sum += i;
          }

//          throw new Exception("Error calculating sum");

            return sum;
        };

        Future<Integer> future = executor.submit(task);

        try {
            System.out.println("Sum is " + future.get());
            System.out.println("Sum done.");
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        } finally {
            executor.shutdown();
        }
    }
}
