package org.example.multithreading;

import java.util.concurrent.*;

public class CallableAndFutureExample {

    public static void main(String[] args) throws Exception {

        ExecutorService executor = Executors.newFixedThreadPool(2);

        // Submit Callable that returns a result

        Future<Integer> future1 = executor.submit(() -> {

            System.out.println("Task 1 executing");

            Thread.sleep(1000);

            return 10;

        });

        Future<Integer> future2 = executor.submit(() -> {

            System.out.println("Task 2 executing");

            Thread.sleep(1500);

            return 20;

        });

        // Get results

        System.out.println("Sum: " + (future1.get() + future2.get()));

        // Check if task is done

        System.out.println("Task 1 done: " + future1.isDone());

        executor.shutdown();

    }

}

