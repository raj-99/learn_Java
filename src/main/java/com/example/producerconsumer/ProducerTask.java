package com.example.producerconsumer;

import java.util.Queue;
import java.util.concurrent.Semaphore;

public class ProducerTask implements Runnable {
    private Queue<Object> q; // store
    private int maxSize; // size of the store.
    private String name; // thread name.
    private Semaphore pSemaphore;
    private Semaphore cSemaphore;

    public ProducerTask(Queue<Object> q, int maxSize, String name, Semaphore pSemaphore, Semaphore cSemaphore) {
        this.q = q;
        this.maxSize = maxSize;
        this.name = name;
        this.pSemaphore = pSemaphore;
        this.cSemaphore = cSemaphore;
    }

    @Override
    public void run() {
        while (true) {
            try {
                pSemaphore.acquire();
            } catch (InterruptedException e) {
                // TODO: handle exception
                e.printStackTrace();
            }

            if (this.q.size() < maxSize) {
                System.out.println("Adding element, task-name" + name);
                this.q.add(new Object());
            }
            cSemaphore.release();
        }
    }
}
