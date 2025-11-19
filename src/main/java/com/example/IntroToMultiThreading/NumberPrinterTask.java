package com.example.IntroToMultiThreading;

public class NumberPrinterTask implements Runnable {
    private int num;
    
    public NumberPrinterTask(int num){
        this.num = num;
    }

    @Override
    public void run() {
        System.out.println("Number: " + num + "\n Current Thread is: " + Thread.currentThread().getName());
    }

}
