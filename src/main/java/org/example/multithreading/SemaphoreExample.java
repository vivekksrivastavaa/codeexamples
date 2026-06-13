package org.example.multithreading;

import java.util.concurrent.*;

public class SemaphoreExample {

    public static void main(String[] args) {

        Semaphore semaphore = new Semaphore(2); // Only 2 threads can access at a time

        for(int i = 0; i < 5; i++) {

            int threadNum = i;

            new Thread(() -> {

                try {

                    System.out.println("Thread " + threadNum + " waiting for permit");

                    semaphore.acquire(); // Acquire a permit

                    System.out.println("Thread " + threadNum + " got permit");

                    Thread.sleep(2000);

                    System.out.println("Thread " + threadNum + " releasing permit");

                } catch(InterruptedException e) {

                    e.printStackTrace();

                } finally {

                    semaphore.release(); // Release the permit

                }

            }).start();

        }

    }

}

