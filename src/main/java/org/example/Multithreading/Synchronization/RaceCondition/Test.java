package org.example.Multithreading.Synchronization.RaceCondition;

public class Test {
    public static void main(String[] args) {
        Counter counter = new Counter();
//        here same object is shared with two different thread this leads to RACE CONDITION
        MyThread t1 = new MyThread(counter);
        MyThread t2 = new MyThread(counter);
        t1.start();
        t2.start();
        try{
            t1.join();
            t2.join();
        }catch (Exception e){
            System.out.println(e);
        }
        System.out.println(counter.getCount());
//        PROBLEM----->>>>>>>called as RACE CONDITION
//        when we run we are expecting output is 2000 but may or may not getting in actual
//        but  in some cases when both thread t1,t2 are at same counter increment
//        it will counter increment by 1 only ,so these cases reduces some count


//        SOLUTION OF THIS PROBLEM----->>>>>>>>>>called as MUTUAL EXCLUSION:
//        this insures that multiple thread can not access the same resource
//        use synchronized(this){ body } block so that only one thread can execute this
//        block of code at a time



    }
}
