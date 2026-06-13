package org.example.multithreading;

public class VolatileExample {

    static class Counter {

        private volatile int count = 0; // Volatile ensures visibility across threads

        public void increment() {

            count++;

        }

        public int getCount() {

            return count;

        }

    }

    public static void main(String[] args) throws InterruptedException {

        Counter counter = new Counter();

        Thread writer = new Thread(() -> {

            for(int i = 0; i < 1000; i++) {

                counter.increment();

                try {

                    Thread.sleep(1);

                } catch(InterruptedException e) {

                    e.printStackTrace();

                }

            }

        });

        Thread reader = new Thread(() -> {

            while(counter.getCount() < 1000) {

                System.out.println("Current count: " + counter.getCount());

                try {

                    Thread.sleep(200);

                } catch(InterruptedException e) {

                    e.printStackTrace();

                }

            }

        });

        writer.start();

        reader.start();

        writer.join();

        reader.join();

        System.out.println("Final count: " + counter.getCount());

    }

}

