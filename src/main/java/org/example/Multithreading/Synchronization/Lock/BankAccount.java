package org.example.Multithreading.Synchronization.Lock;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class BankAccount {
    private int balance=1000;


//1)) Implicitly Lock -->synchronized implements Lock interface but
//    DRAWBACK--->>  when database_thread1 is sleep or fetching for long time ,then
//    thread2 is waiting and not getting chance to execute
//           ----------------->>>>>>>>>>>>>>>>>
//    public synchronized void  withdraw(int amount){
//        System.out.println(Thread.currentThread().getName()+"attmepting to withdraw-->  "+amount);
//
//        if(balance>=amount){
//            System.out.println(Thread.currentThread().getName()+"proceeding with withdraw--> "+amount);
//            try{
//                Thread.sleep(3000);
//            }catch (InterruptedException e){
//                System.out.println("InterruptedException is :"+e);
//            }
//            balance-=amount;
//            System.out.println(Thread.currentThread().getName()+"Completed withdrawal.Remaining balance in account :"+balance);
//        }else{
//            System.out.println(Thread.currentThread().getName()+"insufficient balance");
//        }
//    }
//Lock is interface  and ReentrantLock is implementation class of Lock
    private final Lock lock = new ReentrantLock();

    public void  withdraw(int amount){
        System.out.println(Thread.currentThread().getName()+"attmepting to withdraw-->  "+amount);
        try{
            if(lock.tryLock(1000, TimeUnit.MILLISECONDS)){
                if(balance>=amount){
                    try{
                        System.out.println(Thread.currentThread().getName()+"proceeding with withdraw--> "+amount);
                        try{
                            Thread.sleep(3000);
                        }catch (InterruptedException e){
                            Thread.currentThread().interrupt();
                        }
                        balance-=amount;
                        System.out.println(Thread.currentThread().getName()+"Completed withdrawal.Remaining balance in account :"+balance);
                    }catch (Exception e){
                        System.out.println("Eception "+ e);
                    }finally {
                        lock.unlock();
                    }
                }else {
                    System.out.println(Thread.currentThread().getName()+"insufficient balance");
                }
            }else {
                System.out.println(Thread.currentThread().getName()+"-  could not acquire the lock ,will try again later");
            }

        }catch (InterruptedException e){
           Thread.currentThread().interrupt();
        }
    }

}
