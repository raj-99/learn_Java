package com.example.AdvancedConcepts.exceptionhandling;

// Checked Exception. (compileTime)
public class InvalidQuantityException extends Exception {
    public InvalidQuantityException(String message){
        super(message);
    }
}
