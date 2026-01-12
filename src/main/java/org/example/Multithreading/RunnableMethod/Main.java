package org.example.Multithreading.RunnableMethod;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

//Runnable type Tb use krenge jbb ek class dusri class ko extend kr rhi ho
//        SYNTAX:  public class A extends B implements Runnable{
//    }  because java does not support multiple inheritance

        World world = new World();
        Thread t1 = new Thread(world);
        t1.start();
        for (; ; ){
            System.out.println("Main");
        }
    }
}