package com.example.SyncProblems;

import java.util.concurrent.locks.Lock;

public class Adder implements Runnable {
    private Count count;
    // private Lock lock;

    // public Adder(Count count, Lock lock) {
    // this.count = count;
    // this.lock = lock;
    // }
    public Adder(Count count) {
        this.count = count;
    }

    @Override
    public void run() {
        // TAKE HERE TO OPTIMISE
        synchronized (count) {
            for (int i = 0; i < 100000000; i++) {

                // TAKE LOCK
                // lock.lock();

                // CRITICAL SECTION
                this.count.incrementValue(i);

                // RELEASE LOCK
                // lock.unlock();

            }
        }

        // RELEASE HERE TO OPTIMISE
    }

}
