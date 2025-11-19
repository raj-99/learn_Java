package com.example.AdvancedConcepts.FunctionalInterfaces;

import java.util.function.BinaryOperator;
import java.util.function.Consumer;

public class Client {
    public static void main(String[] args) {
        // Anonymized classes
        Consumer<String> consumer = new Consumer<String>() {
            @Override
            public void accept(String t){
                System.out.println("Hello: " + t);
            }
        };
        consumer.accept("Rachit");

        // LAMBDA

        Consumer<String> consumer2 = (x) -> {
            System.out.println("Hello LAMBDA: " + x);
        };
        consumer2.accept("Rachit");

        // Lambda Expressions
        for(int i=0;i<10;i++){
            Consumer<String> consumer3 = (x) -> {
                System.out.println("Hello: "+x);
            };
            consumer3.accept("Yash Jain");
            consumer3.accept("M Vikas");
            consumer3.accept("Sanjay");
        }

              // BinaryOperator.

        BinaryOperator<Integer> binaryOperator = (x,y) ->{
            return x+y;
        };
        Integer output =  binaryOperator.apply(1, 2);
        System.out.println("Output: " + output);

        
        // RUNNABLE.
        // () ---> INPUT
        // {} ---> METHOD BODY.

        Runnable r = () -> {
            System.out.println("New Thread: " + Thread.currentThread().getId());
        };

        Thread t = new Thread(r);
        t.start();


        // If your line of code in the function is 1 line...
        // dont even need. {}

        Thread t2 = new Thread(() -> System.out.println("Hellooo WOrlddddd!!!!"));
        t2.start();

        

    }
}
