package org.example.multithreading;

import java.util.concurrent.*;

public class ForkJoinExample {

    static class SumTask extends RecursiveTask<Long> {

        private long[] array;

        private int start;

        private int end;

        private final int THRESHOLD = 10;

        public SumTask(long[] array, int start, int end) {

            this.array = array;

            this.start = start;

            this.end = end;

        }

        @Override

        protected Long compute() {

            if(end - start <= THRESHOLD) {

                long sum = 0;

                for(int i = start; i < end; i++) {

                    sum += array[i];

                }

                return sum;

            } else {

                int mid = (start + end) / 2;

                SumTask leftTask = new SumTask(array, start, mid);

                SumTask rightTask = new SumTask(array, mid, end);

                leftTask.fork();

                Long rightResult = rightTask.compute();

                Long leftResult = leftTask.join();

                return leftResult + rightResult;

            }

        }

    }

    public static void main(String[] args) {

        long[] array = new long[1000];

        for(int i = 0; i < array.length; i++) {

            array[i] = i + 1;

        }

        ForkJoinPool pool = ForkJoinPool.commonPool();

        SumTask task = new SumTask(array, 0, array.length);

        Long result = pool.invoke(task);

        System.out.println("Sum: " + result);

    }

}

