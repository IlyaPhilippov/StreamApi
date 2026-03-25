package com.streams;

import java.util.concurrent.RecursiveTask;

public class FactorialTask extends RecursiveTask<Long> {

    private static final int THRESHOLD = 4;

    private long n;

    public FactorialTask(long n) {
        this.n = n;
    }

    @Override
    protected Long compute() {
        if (n <= THRESHOLD) {

            long result = 1;
            for (long i = 1; i <= n; i++) {
                result *= i;
            }
            return result;

        } else {

            FactorialTask subTask = new FactorialTask(n - 1);
            subTask.fork();

            long result = subTask.join();
            return result * n;

        }
    }
}
