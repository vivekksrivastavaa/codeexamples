package org.example.multithreading;

public class ThreadSleepExample {

    public static void main(String[] args) {

        Thread t1 = new Thread(() -> {

            for(int i = 0; i < 5; i++) {

                System.out.println("Thread: " + i);

                try {

                    Thread.sleep(1000); // Sleep for 1 second

                } catch(InterruptedException e) {

                    e.printStackTrace();

                }

            }

        });

        t1.start();

    }

}

