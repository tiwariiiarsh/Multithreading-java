package org.example.Multithreading.Synchronization.Lock;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class FairnessLock {
    private  final Lock fairLock = new ReentrantLock(true);  //fair lock
//    true krne se -->> koi bhi thread starvation(infinity wait) me nhi jaegi
//Lock lock = new ReentrantLock(false); // unfair (default)            .
    public void setFairLock(){
        fairLock.lock();
        try{
            System.out.println(Thread.currentThread().getName()+"  -  acquired the lock");
        }catch (Exception e){
            System.out.println("Exception "+e);
        }finally {
            System.out.println(Thread.currentThread().getName()+" -  finishes the lock");
            fairLock.unlock();
        }
    }

    public static void main(String[] args) throws InterruptedException {
        FairnessLock  FairL = new FairnessLock();
        Runnable task = new Runnable() {
            @Override
            public void run() {
                FairL.setFairLock();
            }
        };


        Thread t1 = new Thread(task,"Thread-1:");
        Thread t2 = new Thread(task,"Thread-2:");
        Thread t3 = new Thread(task,"Thread-3:");

        t1.start();
//        Thread.sleep(50);
        t2.start();
//        Thread.sleep(50);
        t3.start();
    }
}
