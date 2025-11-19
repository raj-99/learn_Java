package com.example.producerconsumer;

import java.util.Queue;
import java.util.concurrent.Semaphore;

public class ConsumerTask implements Runnable {
    private Queue<Object> q;
    private int maxSize;
    private String name;
    private Semaphore producerSemaphore;
    private Semaphore consumerSemaphore;

    public ConsumerTask(Queue<Object> q, int maxSize, String name, Semaphore pSemaphore, Semaphore cSemaphore) {
        this.q = q;
        this.maxSize = maxSize;
        this.name = name;
        this.producerSemaphore = pSemaphore;
        this.consumerSemaphore = cSemaphore;
    }

    // P1 --> P2 -- > C1
    @Override
    public void run() {
        while (true) {
            try {
                consumerSemaphore.acquire(); // DECREASING THE VALUE
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            if (this.q.size() > 0) {
                System.out.println("Removing element, task-name" + name);
                this.q.remove(); // when am trying to remove.. it gives me
            }
            // S3. release
            producerSemaphore.release(); // INCREASING THE VALUE
            System.out.println("Outside critical");
        }
    }
}
