package org.example.Multithreading.Synchronization.Lock;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class ReadWriteCounter {

    private  int  count=0;

    private final ReadWriteLock lock = new  ReentrantReadWriteLock();
    private final Lock ReadLock = lock.readLock();
    private final Lock WriteLock = lock.writeLock();


    public void increement(){
        WriteLock.lock();
        try{
            count++;
        }catch (Exception e){
            System.out.println("Exception:-"+e);
        }finally {
            WriteLock.unlock();
        }
    }

    public int getCount() {
        ReadLock.lock();
        try {
           return count;
        } catch (Exception e) {
            System.out.println("Exception:-" + e);
        }finally {
            ReadLock.unlock();
        }
        return 0;

    }

    public static void main(String[] args) {
        ReadWriteCounter counter = new ReadWriteCounter();

        Runnable readTask = new Runnable() {
            @Override
            public void run() {
                for (int i=0;i<10;i++){
                    System.out.println(Thread.currentThread().getName()+" read: "+counter.getCount());
                }
            }
        };



        Runnable WriteTask = new Runnable() {
            @Override
            public void run() {
                for (int i=0;i<10;i++){
                    System.out.println(Thread.currentThread().getName()+" write: "+counter.increement());
                }
            }
        };
    }


}

