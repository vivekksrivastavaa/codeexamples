package org.example.multithreading;

public class ThreadJoinExample {

    public static void main(String[] args) throws InterruptedException {

        Thread t1 = new Thread(() -> {

            for(int i = 0; i < 3; i++) {

                System.out.println("T1: " + i);

                try {

                    Thread.sleep(500);

                } catch(InterruptedException e) {

                    e.printStackTrace();

                }

            }

        });

        Thread t2 = new Thread(() -> {

            for(int i = 0; i < 3; i++) {

                System.out.println("T2: " + i);

                try {

                    Thread.sleep(500);

                } catch(InterruptedException e) {

                    e.printStackTrace();

                }

            }

        });

        t1.start();

        t2.start();

        t1.join(); // Main thread waits for t1 to complete

        t2.join(); // Main thread waits for t2 to complete

        System.out.println("Both threads finished");

    }

}

