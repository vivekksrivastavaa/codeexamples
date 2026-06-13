package org.example.multithreading;

import java.util.concurrent.*;

public class CountDownLatchExample {

    public static void main(String[] args) throws InterruptedException {

        int numThreads = 3;

        CountDownLatch latch = new CountDownLatch(numThreads);

        for(int i = 0; i < numThreads; i++) {

            int taskNum = i;

            new Thread(() -> {

                try {

                    System.out.println("Task " + taskNum + " started");

                    Thread.sleep((long)(Math.random() * 2000));

                    System.out.println("Task " + taskNum + " completed");

                } catch(InterruptedException e) {

                    e.printStackTrace();

                } finally {

                    latch.countDown(); // Decrement the latch count

                }

            }).start();

        }

        System.out.println("Main thread waiting...");

        latch.await(); // Main thread waits until count reaches 0

        System.out.println("All tasks completed!");

    }

}

