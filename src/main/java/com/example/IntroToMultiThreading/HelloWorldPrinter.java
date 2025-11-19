package com.example.IntroToMultiThreading;

public class HelloWorldPrinter implements Runnable {

    @Override
    public void run() {
        // TODO Auto-generated method stub
        printHW();
    }

    public void printHW(){
        System.out.println("Hello World, name: " + Thread.currentThread().getName());
    }

}
