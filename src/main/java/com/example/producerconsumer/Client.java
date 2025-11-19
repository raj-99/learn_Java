package com.example.producerconsumer;

import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.Semaphore;

public class Client {
    public static void main(String[] args) {
        Queue<Object> q = new LinkedList(); // shirt store.

        Semaphore producerSemaphore = new Semaphore(5);
        Semaphore consumerSemaphore = new Semaphore(0);

        // multiple tasks for producer...
        ProducerTask p1 = new ProducerTask(q, 6, "p1", producerSemaphore, consumerSemaphore);
        ProducerTask p2 = new ProducerTask(q, 6, "p2", producerSemaphore, consumerSemaphore);
        ProducerTask p3 = new ProducerTask(q, 6, "p3", producerSemaphore, consumerSemaphore);

        // multiple tasks for consumer...
        ConsumerTask c1 = new ConsumerTask(q, 6, "c1", producerSemaphore, consumerSemaphore);
        ConsumerTask c2 = new ConsumerTask(q, 6, "c2", producerSemaphore, consumerSemaphore);
        ConsumerTask c3 = new ConsumerTask(q, 6, "c3", producerSemaphore, consumerSemaphore);
        ConsumerTask c4 = new ConsumerTask(q, 6, "c4", producerSemaphore, consumerSemaphore);
        ConsumerTask c5 = new ConsumerTask(q, 6, "c5", producerSemaphore, consumerSemaphore);
        ConsumerTask c6 = new ConsumerTask(q, 6, "c6", producerSemaphore, consumerSemaphore);

        Thread t1 = new Thread(p1);
        t1.start();
        Thread t2 = new Thread(p2);
        t2.start();
        Thread t3 = new Thread(p3);
        t3.start();

        Thread ct1 = new Thread(c1);
        ct1.start();
        Thread ct2 = new Thread(c2);
        ct2.start();
        Thread ct3 = new Thread(c3);
        ct3.start();
        Thread ct4 = new Thread(c4);
        ct4.start();
        Thread ct5 = new Thread(c5);
        ct5.start();
        Thread ct6 = new Thread(c6);
        ct6.start();


    }
}
