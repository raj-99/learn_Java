package com.example.SyncProblems;

import java.util.concurrent.locks.Lock;

public class Subtractor implements Runnable {
    private Count count;
    // private Lock lock;

    // public Subtractor(Count count, Lock lock) {
    public Subtractor(Count count) {
        this.count = count;
        // this.lock = lock;
    }

    @Override
    public void run() {
        synchronized (count) {
            for (int i = 1; i < 100000000; i++) {
                // lock.lock();
                
                this.count.incrementValue(-i);
                // lock.unlock();
            }
        }
    }
}
