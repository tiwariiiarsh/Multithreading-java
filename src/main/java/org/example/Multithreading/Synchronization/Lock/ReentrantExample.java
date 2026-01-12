package org.example.Multithreading.Synchronization.Lock;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class ReentrantExample {
    private final Lock lock = new ReentrantLock();

//  DEADLOCK----->>>>>>>  In which lock of innerlock is dependent
// on lock of outerlock &&&&& lock of outer lock is dependent on lock of outerlock

//   SOLUTION OF DEADLOCK ------>>>>>>>>ReentrantLock()  Interface
//   ParentLock(ChildLock)-->>This is possible
    public void outerLock(){
        lock.lock();
        try{
            System.out.println("Outer Lock");
            InnerLock();
        }finally {
            lock.unlock();
        }
    }

    public void InnerLock(){
        lock.lock();
        try{
            System.out.println("Inner Lock");

        }finally {
            lock.unlock();
        }
    }

    public static void main(String[] args) {
        ReentrantExample Example = new ReentrantExample();
        Example.outerLock();
    }
}



//       lock()  v/s  lockInterruptibly()


//  <<<<<<<<<<<-----------------lock()------------>>>>>>>>>>>>
//Agar ek thread lock lene jaata hai aur lock kisi aur ke paas hai →
//Wo indefinitely wait karega, chahe usko interrupt() bhi kar do.

// <<<<<<<<----------lockInterruptibly()---------->>>>>>>>
//Agar ek thread lock lene jaata hai aur lock kisi aur ke paas hai →
//Wo wait karega, lekin agar us beech me usko interrupt kar diya jaye, to turant wait tod dega aur InterruptedException throw karega.