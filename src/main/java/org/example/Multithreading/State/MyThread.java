package org.example.Multithreading.State;

public class MyThread extends  Thread{
    @Override
    public void run() {
        System.out.println("Running");
        try {
            Thread.sleep(2000);
            System.out.println("2sec sleep me tha t1  ");
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public static void main(String[] args) throws InterruptedException {
        MyThread t1= new MyThread();
        System.out.println(t1.getState());  //NEW STATE
        t1.start();
        System.out.println(t1.getState());   //    RUNNABLE STATE
//        t1 ko sleep kra diya toh run method executed hone lga
        t1.sleep(100);
//        t1 ko 2sec ke liye upr sleep kra diya h toh TIMED_WAITING STATE
        System.out.println(t1.getState());

//        here main method is waiting for t1 to get finished
        t1.join();
//        t1 state will be TERMINATED
        System.out.println(t1.getState());

    }
}
