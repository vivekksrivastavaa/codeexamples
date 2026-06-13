package org.example.multithreading;

import java.util.concurrent.*;

public class ScheduledExecutorExample {

    public static void main(String[] args) throws InterruptedException {

        ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(2);

        // Schedule a task to run after 2 seconds delay

        ScheduledFuture<?> future1 = scheduler.schedule(() -> {

            System.out.println("Delayed task executed");

        }, 2, TimeUnit.SECONDS);

        // Schedule a task to run repeatedly every 1 second

        ScheduledFuture<?> future2 = scheduler.scheduleAtFixedRate(() -> {

            System.out.println("Repeating task at: " + System.currentTimeMillis());

        }, 0, 1, TimeUnit.SECONDS);

        // Let it run for 5 seconds

        Thread.sleep(5000);

        future2.cancel(false);

        scheduler.shutdown();

    }

}

