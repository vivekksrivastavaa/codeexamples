package org.example.multithreading;

import java.util.concurrent.*;

public class ConcurrentCollectionsExample {

    public static void main(String[] args) throws InterruptedException {

        ConcurrentHashMap<String, Integer> map = new ConcurrentHashMap<>();

        ExecutorService executor = Executors.newFixedThreadPool(3);

        for(int i = 0; i < 3; i++) {

            int threadNum = i;

            executor.submit(() -> {

                for(int j = 0; j < 5; j++) {

                    map.put("Thread-" + threadNum + "-Item-" + j, j);

                    System.out.println("Thread " + threadNum + " put: " + j);

                }

            });

        }

        executor.shutdown();

        executor.awaitTermination(10, TimeUnit.SECONDS);

        System.out.println("Final map: " + map);

        // ConcurrentLinkedQueue example

        ConcurrentLinkedQueue<String> queue = new ConcurrentLinkedQueue<>();

        queue.add("A");

        queue.add("B");

        queue.add("C");

        System.out.println("Queue: " + queue);

    }

}

