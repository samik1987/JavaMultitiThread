package org.example;

public class MyRunnableThread implements Runnable {

    @Override
    public void run() {

        for(int i=1;i<=10;i++) {

            System.out.println("I am here from Runnable "+i+" for thread ="+Thread.currentThread().getName());

            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

        }

    }
}
