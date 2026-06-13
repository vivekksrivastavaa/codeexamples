package org.example;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/**
 * Java 21 Virtual Threads Example
 *
 * Virtual Threads are lightweight threads that make it easier to write, maintain,
 * and observe high-throughput concurrent applications.
 *
 * Key Features:
 * - Lightweight: Can create millions of virtual threads
 * - Cheap to create and destroy: No OS thread allocation overhead
 * - Easier programming model: Write sequential code without callbacks
 * - Better observability: Stack traces are meaningful
 *
 * Requires: Java 21+
 */
public class VirtualThreadExample {

    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss.SSS");
    private static final String HEADER = "=== Java 21 Virtual Threads Examples ===\n";

    public static void main(String[] args) {
        System.out.println(HEADER);

        // Example 1: Basic virtual thread creation
        System.out.println("--- Example 1: Basic Virtual Thread Creation ---");
        example1BasicVirtualThread();

        // Example 2: Virtual threads with executor service
        System.out.println("\n--- Example 2: Virtual Thread Executor Service ---");
        example2VirtualThreadExecutor();

        // Example 3: Creating multiple virtual threads
        System.out.println("\n--- Example 3: Multiple Virtual Threads ---");
        example3MultipleVirtualThreads();

        // Example 4: Virtual thread with task submission
        System.out.println("\n--- Example 4: Task Submission to Virtual Executor ---");
        example4TaskSubmission();

        // Example 5: Simulating high concurrency
        System.out.println("\n--- Example 5: High Concurrency Simulation (10,000 tasks) ---");
        example5HighConcurrency();

        // Example 6: Virtual thread vs Platform thread overhead
        System.out.println("\n--- Example 6: Virtual Threads vs Platform Threads (Comparison) ---");
        example6ThreadComparison();

        // Example 7: Virtual threads with exception handling
        System.out.println("\n--- Example 7: Exception Handling in Virtual Threads ---");
        example7ExceptionHandling();

        // Example 8: Virtual threads with coordination
        System.out.println("\n--- Example 8: Virtual Thread Coordination ---");
        example8VirtualThreadCoordination();
    }

    /**
     * Example 1: Create and start a basic virtual thread
     */
    private static void example1BasicVirtualThread() {
        // Create a virtual thread using Thread.ofVirtual()
        Thread vt = Thread.ofVirtual()
                .name("vt-1")
                .start(() -> {
                    System.out.println("[" + getTime() + "] Virtual thread: " + Thread.currentThread().getName());
                    System.out.println("Is virtual: " + Thread.currentThread().isVirtual());
                });

        try {
            vt.join(); // Wait for thread to complete
            System.out.println("[" + getTime() + "] Virtual thread completed");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    /**
     * Example 2: Use ExecutorService with virtual threads
     * This is the recommended way for managing multiple virtual threads
     */
    private static void example2VirtualThreadExecutor() {
        // Create an executor that uses virtual threads
        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            System.out.println("[" + getTime() + "] Executor created");

            // Submit a task
            executor.submit(() -> {
                simulateWork("Task 1", 2000);
            });

            executor.submit(() -> {
                simulateWork("Task 2", 1500);
            });

            executor.submit(() -> {
                simulateWork("Task 3", 1000);
            });

            // Shutdown and wait for completion
            executor.shutdown();
            if (executor.awaitTermination(10, TimeUnit.SECONDS)) {
                System.out.println("[" + getTime() + "] All tasks completed");
            } else {
                System.out.println("Timeout waiting for tasks");
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    /**
     * Example 3: Create many virtual threads concurrently
     */
    private static void example3MultipleVirtualThreads() {
        List<Thread> threads = new ArrayList<>();
        int threadCount = 5;

        System.out.println("[" + getTime() + "] Creating " + threadCount + " virtual threads");

        for (int i = 1; i <= threadCount; i++) {
            final int threadNum = i;
            Thread vt = Thread.ofVirtual()
                    .name("vt-worker-" + i)
                    .start(() -> {
                        System.out.println("[" + getTime() + "] " + Thread.currentThread().getName()
                            + " started");
                        simulateWork("Thread-" + threadNum, 1000 + (threadNum * 500));
                        System.out.println("[" + getTime() + "] " + Thread.currentThread().getName()
                            + " finished");
                    });
            threads.add(vt);
        }

        // Wait for all threads to complete
        for (Thread thread : threads) {
            try {
                thread.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        System.out.println("[" + getTime() + "] All virtual threads completed");
    }

    /**
     * Example 4: Submit tasks and get futures for results
     */
    private static void example4TaskSubmission() {
        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            List<Future<String>> futures = new ArrayList<>();

            System.out.println("[" + getTime() + "] Submitting 3 tasks");

            for (int i = 1; i <= 3; i++) {
                final int taskNum = i;
                Future<String> future = executor.submit(() -> {
                    simulateWork("Task-" + taskNum, 1000 + (taskNum * 500));
                    return "Result from Task " + taskNum;
                });
                futures.add(future);
            }

            System.out.println("[" + getTime() + "] Collecting results");
            for (int i = 0; i < futures.size(); i++) {
                try {
                    String result = futures.get(i).get();
                    System.out.println("[" + getTime() + "] " + result);
                } catch (ExecutionException e) {
                    System.out.println("Task failed: " + e.getCause().getMessage());
                }
            }

            executor.shutdown();
            executor.awaitTermination(10, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    /**
     * Example 5: Demonstrate high concurrency with virtual threads
     * Creating 10,000 virtual threads (would be impractical with platform threads)
     */
    private static void example5HighConcurrency() {
        long startTime = System.currentTimeMillis();
        System.out.println("[" + getTime() + "] Starting high concurrency test");

        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            int taskCount = 10000;
            System.out.println("[" + getTime() + "] Submitting " + taskCount + " tasks");

            for (int i = 0; i < taskCount; i++) {
                final int taskId = i;
                executor.submit(() -> {
                    // Simulate I/O operation (short delay)
                    try {
                        Thread.sleep(10 + (taskId % 50));
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                });
            }

            executor.shutdown();
            if (executor.awaitTermination(60, TimeUnit.SECONDS)) {
                long duration = System.currentTimeMillis() - startTime;
                System.out.println("[" + getTime() + "] Completed " + taskCount + " tasks in "
                    + duration + "ms");
                System.out.println("Average time per task: " + (duration / (double) taskCount) + "ms");
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    /**
     * Example 6: Compare virtual threads vs platform threads
     */
    private static void example6ThreadComparison() {
        int iterations = 3;

        // Test with platform threads
        System.out.println("[" + getTime() + "] Testing with platform threads (" + iterations
            + " iterations of 100 tasks)");
        long platformStart = System.nanoTime();

        for (int iter = 0; iter < iterations; iter++) {
            try (var executor = Executors.newFixedThreadPool(10)) {
                for (int i = 0; i < 100; i++) {
                    executor.submit(() -> simulateWork("PlatformTask", 50));
                }
                executor.shutdown();
                executor.awaitTermination(30, TimeUnit.SECONDS);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        long platformDuration = System.nanoTime() - platformStart;

        // Test with virtual threads
        System.out.println("[" + getTime() + "] Testing with virtual threads (" + iterations
            + " iterations of 100 tasks)");
        long virtualStart = System.nanoTime();

        for (int iter = 0; iter < iterations; iter++) {
            try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
                for (int i = 0; i < 100; i++) {
                    executor.submit(() -> simulateWork("VirtualTask", 50));
                }
                executor.shutdown();
                executor.awaitTermination(30, TimeUnit.SECONDS);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        long virtualDuration = System.nanoTime() - virtualStart;

        System.out.println("[" + getTime() + "] Platform threads duration: "
            + (platformDuration / 1_000_000) + "ms");
        System.out.println("[" + getTime() + "] Virtual threads duration: "
            + (virtualDuration / 1_000_000) + "ms");
    }

    /**
     * Example 7: Handle exceptions in virtual threads
     */
    private static void example7ExceptionHandling() {
        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            System.out.println("[" + getTime() + "] Submitting tasks with potential exceptions");

            // Task that completes successfully
            executor.submit(() -> {
                simulateWork("Task-Success", 500);
                System.out.println("[" + getTime() + "] Task-Success completed");
            });

            // Task that throws exception
            executor.submit(() -> {
                try {
                    simulateWork("Task-Error", 500);
                    throw new RuntimeException("Intentional error in Task-Error");
                } catch (RuntimeException e) {
                    System.out.println("[" + getTime() + "] Caught exception: " + e.getMessage());
                }
            });

            // Task with try-catch
            Future<String> future = executor.submit(() -> {
                try {
                    simulateWork("Task-WithFuture", 500);
                    if (Math.random() > 0.5) {
                        throw new Exception("Random exception");
                    }
                    return "Task-WithFuture succeeded";
                } catch (Exception e) {
                    return "Task-WithFuture failed: " + e.getMessage();
                }
            });

            try {
                String result = future.get();
                System.out.println("[" + getTime() + "] " + result);
            } catch (ExecutionException e) {
                System.out.println("[" + getTime() + "] Future execution failed: " + e.getCause());
            }

            executor.shutdown();
            executor.awaitTermination(10, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    /**
     * Example 8: Coordinate multiple virtual threads
     */
    private static void example8VirtualThreadCoordination() {
        System.out.println("[" + getTime() + "] Starting coordinated tasks");

        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            Object lock = new Object();
            List<String> results = new ArrayList<>();

            // Submit multiple coordinated tasks
            for (int i = 1; i <= 5; i++) {
                final int taskNum = i;
                executor.submit(() -> {
                    simulateWork("CoordTask-" + taskNum, 500 + (taskNum * 100));

                    // Coordinate access to shared resource
                    synchronized (lock) {
                        results.add("Task " + taskNum + " completed at " + getTime());
                        System.out.println("[" + getTime() + "] CoordTask-" + taskNum
                            + " added result (total: " + results.size() + ")");
                    }
                });
            }

            executor.shutdown();
            executor.awaitTermination(30, TimeUnit.SECONDS);

            System.out.println("[" + getTime() + "] Final results:");
            for (String result : results) {
                System.out.println("  - " + result);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    /**
     * Helper method to simulate work/I/O operation
     */
    private static void simulateWork(String name, long durationMs) {
        try {
            Thread.sleep(durationMs);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    /**
     * Helper method to get formatted current time
     */
    private static String getTime() {
        return LocalDateTime.now().format(formatter);
    }

    /*
     * VIRTUAL THREADS KEY CONCEPTS:
     *
     * 1. WHAT ARE VIRTUAL THREADS?
     *    - Lightweight threads managed by the JDK, not the OS
     *    - Can create millions of them without OS overhead
     *    - Run on a pool of platform threads (carrier threads)
     *
     * 2. CREATION:
     *    - Thread.ofVirtual().start(() -> { ... });
     *    - Executors.newVirtualThreadPerTaskExecutor()
     *    - Thread.startVirtualThread(() -> { ... })
     *
     * 3. BENEFITS:
     *    - Easier to write concurrent code
     *    - Better resource utilization
     *    - Simpler programming model (no callbacks)
     *    - Better troubleshooting with meaningful stack traces
     *    - Automatic parking when blocking I/O occurs
     *
     * 4. USE CASES:
     *    - High-concurrency I/O-bound applications
     *    - Web servers handling 1M+ connections
     *    - Microservices with many parallel requests
     *    - Tasks with blocking operations
     *
     * 5. LIMITATIONS:
     *    - Not suitable for CPU-intensive tasks
     *    - No separate stack per virtual thread (shares carrier thread stack)
     *    - Cannot be interrupted by System.exit() from outside
     *
     * 6. BEST PRACTICES:
     *    - Use Executors.newVirtualThreadPerTaskExecutor() for multiple tasks
     *    - One virtual thread per task (they're cheap)
     *    - Avoid synchronous blocking when possible
     *    - Monitor CPU usage in high-concurrency scenarios
     *    - Use structured concurrency (Project Loom future features)
     *
     * 7. CHECKING IF A THREAD IS VIRTUAL:
     *    - Thread.currentThread().isVirtual()
     *    - Thread.currentThread().isDaemon() (virtual threads are daemons)
     *
     * 8. PERFORMANCE CONSIDERATIONS:
     *    - Virtual threads have minimal overhead
     *    - Context switching is cheaper than platform threads
     *    - Memory usage per virtual thread is much lower
     *    - Suitable for millions of concurrent connections
     */
}

