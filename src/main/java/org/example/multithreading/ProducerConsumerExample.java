package org.example.multithreading;

import java.util.concurrent.*;

public class ProducerConsumerExample {

    static class ProducerConsumer {

        private BlockingQueue<Integer> queue = new LinkedBlockingQueue<>(5);

        public void produce() throws InterruptedException {

            for(int i = 1; i <= 10; i++) {

                queue.put(i);

                System.out.println("Produced: " + i);

                Thread.sleep(500);

            }

        }

        public void consume() throws InterruptedException {

            while(true) {

                Integer item = queue.take();

                System.out.println("Consumed: " + item);

                Thread.sleep(1000);

            }

        }

    }

    public static void main(String[] args) {

        ProducerConsumer pc = new ProducerConsumer();

        Thread producer = new Thread(() -> {

            try {

                pc.produce();

            } catch(InterruptedException e) {

                e.printStackTrace();

            }

        });

        Thread consumer = new Thread(() -> {

            try {

                pc.consume();

            } catch(InterruptedException e) {

                e.printStackTrace();

            }

        });

        producer.start();

        consumer.start();

    }

}

