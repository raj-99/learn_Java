package com.example.MultiThreadedMergeSort;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

public class MergeSorter implements  Callable<List<Integer>> {
    private List<Integer> arrayToSort;
    private ExecutorService executorService;

    public MergeSorter(List<Integer> arrayToSort, ExecutorService exec){
        this.arrayToSort = arrayToSort;
        this.executorService = exec;
    }



    @Override
    public List<Integer> call() throws Exception {
        System.out.println("New Thread: " + arrayToSort + " Name: " + Thread.currentThread().getName());
        

        //Step 1 -> BASE CONDITION
        if(arrayToSort.size() <= 1){
            return arrayToSort;
        }
        
        //Step 2 -> FIND MID
        int mid = arrayToSort.size() / 2;

        // Step 3 -> Create LEFT ARRAY
        List<Integer> leftArray = new ArrayList<>();
        for(int i = 0; i< mid; i++){
            leftArray.add(arrayToSort.get(i));
        }

        // Step 4 -> Create RIGHT ARRAY
        List<Integer> rightArray = new ArrayList<>();
        for(int i = mid; i<arrayToSort.size(); i++){
            rightArray.add(arrayToSort.get(i));
        }

        // Step 5 -> Recursively call MERGE SORT
        MergeSorter leftMergeSorter = new MergeSorter(leftArray,executorService);
        MergeSorter rightMergeSorter = new MergeSorter(rightArray,executorService);

        Future<List<Integer>> leftSortedArrayFuture = executorService.submit(leftMergeSorter);
        Future<List<Integer>> rightSortedArrayFuture = executorService.submit(rightMergeSorter);

        List<Integer> sortedArray = new ArrayList<>();
        int i = 0;
        int j = 0;

        List<Integer> leftSortedArray = leftSortedArrayFuture.get();
        List<Integer> rightSortedArray = rightSortedArrayFuture.get();



        while (i < leftSortedArray.size() && j < rightSortedArray.size()) {
            if (leftSortedArray.get(i) < rightSortedArray.get(j)) {
                sortedArray.add(leftSortedArray.get(i));
                ++i;
            } else {
                sortedArray.add(rightSortedArray.get(j));
                ++j;
            }
        }

        // Merging remaining any leftArray values.
        while (i < leftSortedArray.size()) {
            sortedArray.add(leftSortedArray.get(i));
            ++i;
        }

        // Merging remaining any rightArray values.
        while (j < rightSortedArray.size()) {
            sortedArray.add(rightSortedArray.get(j));
            ++j;
        }

        return sortedArray;
    }
}