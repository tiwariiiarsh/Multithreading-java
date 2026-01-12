package org.example.Multithreading.ExtendsMethod;

public class Main {
    public static void main(String[] args) {

        world world = new world();   //new state
        world.start();  //Runnable state:waiting for CPU allocation
//      As CPU is allocated to world then it will be in Running State

        for (; ; ) {
            System.out.println("hello");
        }



    }
}
