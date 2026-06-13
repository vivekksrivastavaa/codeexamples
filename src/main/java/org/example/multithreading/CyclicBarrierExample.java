package org.example.multithreading;

import java.util.concurrent.*;

public class CyclicBarrierExample {

    public static void main(String[] args) {

        CyclicBarrier barrier = new CyclicBarrier(3, () -> {

            System.out.println("All threads reached barrier!");

        });

        for(int i = 0; i < 3; i++) {

            int threadNum = i;

            new Thread(() -> {

                try {

                    System.out.println("Thread " + threadNum + " is working");

                    Thread.sleep((long)(Math.random() * 2000));

                    System.out.println("Thread " + threadNum + " waiting at barrier");

                    barrier.await(); // Wait for all threads to reach this point

                    System.out.println("Thread " + threadNum + " resumed after barrier");

                } catch(InterruptedException | BrokenBarrierException e) {

                    e.printStackTrace();

                }

            }).start();

        }

    }

}

