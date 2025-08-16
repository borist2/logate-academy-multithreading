package com.logate.academy;

// Primjer koristeci Runnable interfejs

public class HelloRunnable implements Runnable
{
    @Override
    public void run()
    {
        System.out.println("Hello from a runnable!");
    }

    public static void main(String[] args)
    {
        Thread thread = new Thread(new HelloRunnable());
        thread.start();
    }
}
