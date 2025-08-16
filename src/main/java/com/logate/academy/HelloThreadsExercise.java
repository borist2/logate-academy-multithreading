package com.logate.academy;

// Vjezba: Napiši program koji pokreće 3 thread-a koji štampaju poruku "Hello from Thread-X”, gdje je X 1,2,3 i main thread štampa poruku "Hello from Main”.
// Osiguraj da svaki thread oštampa svoju poruku i onda se završi.
// Na konzoli treba da se pojave sve 4 poruke, redosled može da varira.

public class HelloThreadsExercise
{
    public static void main(String[] args) throws InterruptedException
    {
        Runnable task = () -> System.out.println("Hello from " + Thread.currentThread().getName());

        Thread thread1 = new Thread(task, "Thread-1");
        Thread thread2 = new Thread(task);
        thread2.setName("Thread-2");
        Thread thread3 = new Thread(task, "Thread-3");

        thread1.start();
        thread2.start();
        thread3.start();

        System.out.println("Hello from Main.");

        thread1.join();
        thread2.join();
        thread3.join();
    }
}
