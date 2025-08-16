package com.logate.academy;

public class RaceConditionDemoFix1
{
    static int counter = 0;
    public static void main(String[] args) throws InterruptedException {

        for (int k = 0; k < 10000; k++)
        {
            Runnable incrementTask = () ->
            {
                for (int i = 0; i < 1000; i++)
                {
                    synchronized (RaceConditionDemoFix1.class)
                    {
                        counter++;
                    }
                }
            };

            Thread t1 = new Thread(incrementTask);
            Thread t2 = new Thread(incrementTask);
            t1.start();
            t2.start();
            t1.join();
            t2.join();
            if(counter != 2000)
            {
                System.out.println("Counter = " + counter);
            }

            counter = 0;
        }
    }
}
