package com.example.AdvancedConcepts;

public class Pair<T,V> {

    public T first;
    public V second;

    // Generic method.
    public T getFirst(){
        return first;
    }

    // Generic method.
    public V getSecond(){
        return second;
    }

    /*
     * 
     * For this specific static method, you create a generic variable representation,
     * IS ONLY LIMITED TO THIS METHOD.
     */
    public static <E> E doSomething(E someVar){
        System.out.println("Printing I/P: "+ someVar);
        return someVar;
    }
}


// Pair<String,String> pair = new Pair();
// Pair<Integer, Integer> p2 = new Pair();

// Pair<Integer,String> p4 = new Pair();