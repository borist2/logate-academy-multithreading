package com.logate.academy;

import java.util.concurrent.Executors;

public class ExecutorExercise
{
    public static void main(String[] args)
    {
        var executor = Executors.newFixedThreadPool(3);

        Runnable fileTask = () -> {
            System.out.println("Saving file..." + Thread.currentThread().getName());
            try
            {
                Thread.sleep(500);
            } catch (InterruptedException e)
            {
                System.err.println("File saving was interrupted");
            }
            System.out.println("File saved"  + Thread.currentThread().getName());
        };

        Runnable imageResize = () -> {
            System.out.println("Resizing image..." + Thread.currentThread().getName());
            try
            {
                Thread.sleep(2000);
            } catch (InterruptedException e)
            {
                System.err.println("Image resizing was interrupted");
            }

            System.out.println("Image resized"  + Thread.currentThread().getName());
        };

        Runnable sendEmail = () -> {
            System.out.println("Sending email..."  + Thread.currentThread().getName());
            try
            {
                Thread.sleep(1000);
            } catch (InterruptedException e)
            {
                System.err.println("Email sending was interrupted");
            }

            System.out.println("Email sent"  + Thread.currentThread().getName());
        };


        executor.submit(fileTask);
        executor.submit(imageResize);
        executor.submit(sendEmail);

        executor.shutdown();

    }
}
