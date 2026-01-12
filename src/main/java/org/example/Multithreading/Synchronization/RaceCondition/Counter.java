package org.example.Multithreading.Synchronization.RaceCondition;

public class Counter {
    private  int count=0;

//critical section---->>>>>
// --->>Method1) if you want to synchronized the whole method then use
//    public synchronized  void increment(){
//        count++;
//    }
//-->>Method2) if you want to synchronize one block of code inside method,then use this

    public void increment(){
        synchronized (this){
            count++;
        }

    }


    public int getCount(){
        return count;
    }
}
