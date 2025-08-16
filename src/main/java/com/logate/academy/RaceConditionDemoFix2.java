package com.logate.academy;

import java.util.concurrent.atomic.AtomicInteger;

public class RaceConditionDemoFix2
{
    static AtomicInteger counter = new AtomicInteger(0);

    public static void main(String[] args) throws InterruptedException
    {
        for (int k = 0; k < 10000; k++)
        {
            Runnable incrementTask = () ->
            {
                for (int i = 0; i < 1000; i++)
                {
                    counter.incrementAndGet();
                }
            };

            Thread t1 = new Thread(incrementTask);
            Thread t2 = new Thread(incrementTask);
            t1.start();
            t2.start();
            t1.join();
            t2.join();
            if (counter.get() != 2000)
            {
                System.out.println("Counter = " + counter);
            }

            counter = new AtomicInteger(0);
        }
    }
}
