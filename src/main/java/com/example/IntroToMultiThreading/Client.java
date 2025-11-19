package com.example.IntroToMultiThreading;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Client {
    public static void main(String[] args) {
        // Print Hello World using a new thread.
        HelloWorldPrinter helloWorldPrinter = new HelloWorldPrinter();

        System.out.println("In main function, default thread: "+
            Thread.currentThread().getName());

        // Thread t = new Thread(helloWorldPrinter);
        // t.start();

        // System.out.println("Hello from main .././././.");

        // BAD WAY OF THREADING
        /*for(int i=1; i<=100; i++){
            NumberPrinterTask numberPrinterTask = new NumberPrinterTask(i);
            Thread t = new Thread(numberPrinterTask);
            t.start();
        }*/

        // GOOD WAY OF THREADING ->   EXECUTORSERVICE ---> Read before next class

        /*ExecutorService executorService = Executors.newFixedThreadPool(10);

        for(int i=1; i<=100; i++){
            executorService.submit(new NumberPrinterTask(i));
        }*/

        //Another Method
        ExecutorService executorService2 = Executors.newCachedThreadPool();
        for(int i=1; i<=100; i++){
            executorService2.submit(new NumberPrinterTask(i));
        }

    }

    // I want to print numbers from 1 to 100 each in new thread.

}
