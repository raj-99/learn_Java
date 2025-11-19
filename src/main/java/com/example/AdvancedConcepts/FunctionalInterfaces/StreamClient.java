package com.example.AdvancedConcepts.FunctionalInterfaces;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class StreamClient {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1,2,3,4,5,6,7);

        //Create a stream in JAVA?
        Stream<Integer> stream = list.stream();

        // Way 2
        Stream<Integer> stream2 = Stream.of(1,2,3,4,5,6,7);

        //WORKING WITH STREAMS
        // Print all odd nums in the list

        for(Integer i : list){
            if(i%2 != 0){
                System.out.println("Number: "+ i);
            }
        }

        List<Integer> oddList = list.stream().filter((x) -> (x%2 != 0)).toList();
        System.out.println(oddList);

        /*
         * You have a list of students. Filter out students with marks > 80
        */

        List<Student> students = Arrays.asList(
            new Student("A", 17, 20),
            new Student("B", 20, 50),
            new Student("C", 21, 90) );
        
        List<Student> passedStudents = students.stream().filter((s) -> (s.marks > 80)).toList();
        System.out.println(passedStudents);

        //Access marks of students from stream

         List<Integer> addedMarks = students.stream().map((s) -> (s.age + 10)).toList();
         System.out.println(addedMarks);

         /* 
          * Explore about
          * findAny()
          * anyMatch()
          * findAll()
          */

        
    }
}
