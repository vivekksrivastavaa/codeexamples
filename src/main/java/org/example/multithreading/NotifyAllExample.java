package org.example.multithreading;

public class NotifyAllExample {

    static class Printer {

        private boolean isPrinting = false;

        public synchronized void print(String msg) throws InterruptedException {

            while(isPrinting) {

                wait(); // Wait if printer is busy

            }

            isPrinting = true;

            System.out.println(Thread.currentThread().getName() + " printing: " + msg);

            Thread.sleep(500);

            isPrinting = false;

            notifyAll(); // Notify all waiting threads

        }

    }

    public static void main(String[] args) {

        Printer printer = new Printer();

        for(int i = 0; i < 3; i++) {

            int printNum = i;

            Thread t = new Thread(() -> {

                try {

                    printer.print("Document " + printNum);

                } catch(InterruptedException e) {

                    e.printStackTrace();

                }

            }, "Thread-" + i);

            t.start();

        }

    }

}

