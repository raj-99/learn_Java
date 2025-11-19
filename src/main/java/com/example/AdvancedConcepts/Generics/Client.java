package com.example.AdvancedConcepts.Generics;

import com.example.AdvancedConcepts.Pair;

public class Client {

    public static void main(String[] args) {
        Pair<String, String> pairOfString = new Pair<>();
        pairOfString.first = "Rachit";
        pairOfString.second = "Raj";

        System.out.println("PairOfString: " + pairOfString.getFirst() + " " + pairOfString.getSecond());
        
        Pair<Integer, Double> complexPair = new Pair<>();
        complexPair.first = 191;
        complexPair.second = 191.2;
        System.out.println("PairOfDouble: " + complexPair.getFirst() 
        + " " +  complexPair.getSecond());

    }

}

/**
 * 
 * 
 * 
 * Inheritance in GENERIC METHODS.
 *              Animal
 * 
 * Dog              Lion                Cat
 * 
 * 
 * 
 * Animal a = new Dog();
 * Animal ab = new Lion();
 * 
 * 
 * List<Animal> aList = new ArrayList<>();
 * aList.add(new Dog());
 * 
 * 
 * 
 * List<Dog> dogList  = new ArrayList<>();
 * 
 * dogList.add(new Animal());XXXXX
 * 
 * 
 * 
 * 
 * aList.add(dogs); /// Passing dogList to animals ist...
 * .. NOT ALLOWED HERE......
 * 
 * 
 * 
 * 
 * 
 * 
 * 
 * 
 * 
 * 
 */
