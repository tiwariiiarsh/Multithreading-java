package org.example.Multithreading.ExtendsMethod;


public class world extends Thread{
//    this the run method that we need to override
    @Override
    public void run() {
        System.out.println("world");
    }
}
