package org.example.multithreading;

public class WaitNotifyExample {

    static class Message {

        private String msg;

        public synchronized void put(String msg) throws InterruptedException {

            while(this.msg != null) {

                wait(); // Wait until message is consumed

            }

            this.msg = msg;

            notify(); // Notify consumer

        }

        public synchronized String get() throws InterruptedException {

            while(this.msg == null) {

                wait(); // Wait until message is produced

            }

            String m = this.msg;

            this.msg = null;

            notify(); // Notify producer

            return m;

        }

    }

    public static void main(String[] args) throws InterruptedException {

        Message msg = new Message();

        Thread producer = new Thread(() -> {

            try {

                msg.put("Hello");

                msg.put("World");

                msg.put("Done");

            } catch(InterruptedException e) {

                e.printStackTrace();

            }

        });

        Thread consumer = new Thread(() -> {

            try {

                System.out.println("Received: " + msg.get());

                System.out.println("Received: " + msg.get());

                System.out.println("Received: " + msg.get());

            } catch(InterruptedException e) {

                e.printStackTrace();

            }

        });

        producer.start();

        consumer.start();

    }

}

