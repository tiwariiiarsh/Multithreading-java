package org.example.Multithreading.Synchronization.Lock;

import org.example.Multithreading.Synchronization.RaceCondition.Counter;

public class MyThread extends Thread{
    private Counter counter;

    public MyThread(Counter counter) {
        this.counter = counter;
    }

    @Override
    public void run() {
        for(int i=0;i<1000;i++) {
            counter.increment();
        }

    }
}
