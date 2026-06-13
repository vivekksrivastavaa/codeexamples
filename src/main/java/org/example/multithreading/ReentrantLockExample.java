package org.example.multithreading;

import java.util.concurrent.locks.*;

public class ReentrantLockExample {

    static class Bank {

        private int balance = 1000;

        private ReentrantLock lock = new ReentrantLock();

        public void withdraw(int amount) {

            lock.lock();

            try {

                if(balance >= amount) {

                    Thread.sleep(100);

                    balance -= amount;

                    System.out.println(Thread.currentThread().getName() + " withdrew: " + amount + ", Balance: " + balance);

                } else {

                    System.out.println("Insufficient balance");

                }

            } catch(InterruptedException e) {

                e.printStackTrace();

            } finally {

                lock.unlock();

            }

        }

    }

    public static void main(String[] args) {

        Bank bank = new Bank();

        for(int i = 0; i < 3; i++) {

            new Thread(() -> {

                bank.withdraw(100);

            }, "Thread-" + i).start();

        }

    }

}

