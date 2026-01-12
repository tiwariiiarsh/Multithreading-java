package org.example.Multithreading.Synchronization.Lock;


public class Counter {
    private  int count=0;

    //critical section---->>>>>
    public void increment(){
        synchronized (this){
            count++;
        }

    }
    public int getCount(){
        return count;
    }
}
