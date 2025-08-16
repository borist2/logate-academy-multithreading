package com.logate.academy;

public class RaceConditionExercise
{
    public static void main(String[] args) throws InterruptedException
    {
        for (int k = 0; k < 10000; k++)
        {
            Account acct1 = new Account(1000);
            Account acct2 = new Account(1000);

            Runnable transfer = () ->
            {
                for (int i = 0; i < 100; i++)
                {
                    synchronized (RaceConditionExercise.class)
                    {
                        // transfer $1 from acct1 to acct2
                        if (acct1.balance > 0)
                        {
                            acct1.withdraw(1);
                            acct2.deposit(1);
                        }
                    }
                }
            };

            Thread t1 = new Thread(transfer);
            Thread t2 = new Thread(transfer);
            t1.start();
            t2.start();
            t1.join();
            t2.join();

            if (acct1.balance + acct2.balance != 2000)
            {
                System.out.println("Total balance: " + (acct1.balance + acct2.balance));
            }
        }
    }
}

class Account
{
    int balance;

    Account(int balance)
    {
        this.balance = balance;
    }

    void deposit(int amount)
    {
        balance += amount;
    }

    void withdraw(int amount)
    {
        balance -= amount;
    }
}

