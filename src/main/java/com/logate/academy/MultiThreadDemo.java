package com.logate.academy;

import java.util.Random;

// Štampanje brojeva 1-5 iz dva različita thread-a (uz main). Očekujemo da se brojevi miješaju,
// demonstrirajući konkurentno izvršavanje.

public class MultiThreadDemo
{
    public static void main(String[] args)
    {
        Runnable printNumberTask = () -> {
            String threadName = Thread.currentThread().getName();

            for (int i = 0; i < 5; i++) {
                System.out.println(">" + threadName + ": " + i + "");

                try
                {
                    var randomValue = new Random().nextInt(1000);
                    System.out.println("Sleeping thread "+ threadName +" for " + randomValue + " ms");
                    Thread.sleep(randomValue);
                } catch (InterruptedException e)
                {
                    throw new RuntimeException(e);
                }
            }

            System.out.println(threadName + " finished");

        };


        Thread thread1 = new Thread(printNumberTask, "Thread-1");
        Thread thread2 = new Thread(printNumberTask, "Thread-2");

        System.out.println("Starting threads...");
        thread1.start();
        thread2.start();

        for (int i = 0; i < 5; i++) {
            System.out.println("Main: " + i);

            try
            {
                Thread.sleep(100);
            } catch (InterruptedException e)
            {
                throw new RuntimeException(e);
            }
        }

        System.out.println("Main finished");
        try
        {
            thread1.join();
            thread2.join();

        } catch (InterruptedException e)
        {
            throw new RuntimeException(e);
        }

        System.out.println("All threads finished.");
    }
}
