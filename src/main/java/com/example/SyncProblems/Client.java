package com.example.SyncProblems;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/*
 * 
 * PROBLEM STATEMENT:
 * We need to have two operations being done in parallel on a count variable.
 * Op-1 : Add values from 1-1000000
 * Op-2 : Sub valuesa from 1-1000000 
 * 
 * These should be done parallely and on the same count variable.
 * The initial value of count=0.
 * 
 * COUNT=0
 * 1
 * 2
 * 3
 * 
 * 3-1=2
 * 2-1=1
 * 1-1=0
 * 
 * Expected value of count : 0
 */

public class Client {
    public static void main(String[] args) throws InterruptedException {
        Count c = new Count();
        // Lock lock = new ReentrantLock();
        // Adder adder = new Adder(c, lock);
        // Subtractor subtractor = new Subtractor(c, lock);

        Adder adder = new Adder(c);
        Subtractor subtractor = new Subtractor(c);

        Thread t1 = new Thread(adder);
        Thread t2 = new Thread(subtractor);

        t2.start();
        t1.start();
        

        System.out.println("Value is: "+ c.getValue());
    }
}
