package com.example.MultiThreadedMergeSort;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Client {
    public static void main(String[] args) throws Exception {
        List<Integer> list = List.of(7, 3, 4, 1, 9, 8, 2, 6);

        // STEP 1 -> CREATE EXECUTOR SERVICE

        // ExecutorService executorService = Executors.newFixedThreadPool(20);
        // ExecutorService executorService = Executors.newFixedThreadPool(5);
        ExecutorService executorService = Executors.newCachedThreadPool();

        // STEP 2 -> Create task for merge sort
        MergeSorter mergeSorter = new MergeSorter(list, executorService);
        Future<List<Integer>> result = executorService.submit(mergeSorter);

        System.out.println("Result: "+ result.get());
    }

}
