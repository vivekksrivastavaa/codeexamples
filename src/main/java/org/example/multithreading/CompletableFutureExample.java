package org.example.multithreading;

import java.util.concurrent.CompletableFuture;

public class CompletableFutureExample {

    public static void main(String[] args) throws Exception {

        // Simple CompletableFuture

        CompletableFuture<String> future1 = CompletableFuture.supplyAsync(() -> {

            try {

                Thread.sleep(1000);

            } catch(InterruptedException e) {

                e.printStackTrace();

            }

            return "Hello";

        });

        CompletableFuture<String> future2 = CompletableFuture.supplyAsync(() -> {

            try {

                Thread.sleep(1000);

            } catch(InterruptedException e) {

                e.printStackTrace();

            }

            return "World";

        });

        // Combine results using thenCombine

        CompletableFuture<String> combined = future1.thenCombine(future2, (result1, result2) -> {

            return result1 + " " + result2;

        });

        // Chain operations using thenApply

        CompletableFuture<String> result = combined.thenApply(String::toUpperCase);

        System.out.println("Result: " + result.get());

        // Handle exceptions using exceptionally

        CompletableFuture<Integer> future3 = CompletableFuture.supplyAsync(() -> {

            return 10 / 0; // This will throw exception

        }).exceptionally(ex -> {

            System.out.println("Exception caught: " + ex.getMessage());

            return 0;

        });

        System.out.println("Future3 result: " + future3.get());

    }

}

