package org.example.Multithreading.Synchronization.Lock;

public class Main {
    public static void main(String[] args) {
        BankAccount SBI = new BankAccount();
        Runnable task = new Runnable() {
            @Override
            public void run() {
                SBI.withdraw(500);
            }
        };
        Thread t1 = new Thread(task,"Thread1: ");
        Thread t2 = new Thread(task,"Thread2: ");
        t1.start();
        t2.start();
    }
}
