package org.example.multithreading;

import java.util.concurrent.*;

public class ExecutorFrameworkExample {

    public static void main(String[] args) {

        // Create a thread pool with 3 threads

        ExecutorService executor = Executors.newFixedThreadPool(3);

        // Submit tasks

        for(int i = 0; i < 5; i++) {

            int taskNum = i;

            executor.submit(() -> {

                System.out.println("Task " + taskNum + " by " + Thread.currentThread().getName());

                try {

                    Thread.sleep(1000);

                } catch(InterruptedException e) {

                    e.printStackTrace();

                }

            });

        }

        executor.shutdown();

        try {

            if(!executor.awaitTermination(10, TimeUnit.SECONDS)) {

                executor.shutdownNow();

            }

            System.out.println("All tasks completed");

        } catch(InterruptedException e) {

            executor.shutdownNow();

            e.printStackTrace();

        }

    }

}

