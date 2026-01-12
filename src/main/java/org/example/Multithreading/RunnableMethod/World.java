package org.example.Multithreading.RunnableMethod;

public class World implements Runnable{
    @Override
    public void run() {
        for (; ;) {
            System.out.println("Hello");
        }
    }
}
