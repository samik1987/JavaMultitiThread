package org.example;

import java.time.Duration;
import java.time.LocalDateTime;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws InterruptedException {


        LocalDateTime startTime = LocalDateTime.now();

        System.out.println("Hello and welcome! By Thread= " +Thread.currentThread().getName() );

//         MyThread normObj = new MyThread();
//         normObj.Show();



         MyThread t0 = new MyThread();
         t0.start();
//         t1.start();
//         //t1.start();
//
       Thread t1 = new MyThread();
       t1.start();

  //      MyRunnableThread rt1 = new MyRunnableThread();
 //       rt1.run();
//
//
        MyRunnableThread rt2 = new MyRunnableThread();

        Thread t2 = new Thread(rt2);
        t2.start();
//
//        Runnable rt3 = new Runnable() {
//            @Override
//            public void run() {
//
//                for(int i=1;i<=10;i++) {
//
//                    System.out.println("I am here from Runnable rt3 "+i+" for thread ="+Thread.currentThread().getName());
//
//                    try {
//                        Thread.sleep(1000);
//                    } catch (InterruptedException e) {
//                        throw new RuntimeException(e);
//                    }
//
//                }
//
//            }
//        };
//
//        Thread t4 = new Thread(rt3);
//        t4.start();
//
//        t1.join();
//        t2.join();
//
       System.out.println("Is t0 Alive ="+ t1.isAlive());
//
        t0.join();
        System.out.println("Is t0 Alive ="+ t1.isAlive());
        t1.join();
        t2.join();

        System.out.println("Is t0 Alive ="+ t1.isAlive());

//
//        System.out.println("Is t1 Alive ="+ t1.isAlive());



        System.out.println("BYE from Application for thread ="+Thread.currentThread().getName());

        LocalDateTime endTime = LocalDateTime.now();

        long seconds = Duration.between(startTime , endTime).getSeconds();
        System.out.println("Total Execution time ="+ seconds + " sec.");


    }
}