package com.example.AdvancedConcepts.Generics.LabSession.InventoryManagement;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import com.example.AdvancedConcepts.exceptionhandling.DuplicationItemException;
import com.example.AdvancedConcepts.exceptionhandling.InvalidQuantityException;

public class Inventory<T extends Item> {
    private Map<String, T> items;

    public Inventory(Map<String, T> items) {
        this.items = items;
    }

    public void add(T itemT) throws InvalidQuantityException {
        /**
         * Do the validations later by self.
         */
        if(itemT.getQuantity() < 0 || itemT.getQuantity() > 1000){
            throw new InvalidQuantityException("Item Quantity is Invalid");
        }

        if(items.containsKey(itemT.getId())){
            throw new DuplicationItemException("Item is a duplicate");
        }
        items.put(itemT.getId(), itemT);
    }

    public void remove(String id) {
        items.remove(id);
    }

    public List<T> getAll() {
        return new ArrayList<>(items.values());
    }

    public T get(String id) {
        // if item is present or not -- check
        return items.get(id);
    }

    public List<T> filterByPrice(double minPrice, double maxPrice) {
        List<T> filtered = new ArrayList<>();
        for (T item : items.values()) {
            if (item.getPrice() >= minPrice && item.getPrice() <= maxPrice) {
                filtered.add(item);
            }
        }
        return filtered;
    }

    public List<T> filterByAvailability() {
        List<T> filtered = new ArrayList<>();
        for (T item : items.values()) {
            if (item.getQuantity() > 0) {
                filtered.add(item);
            }
        }
        return filtered;
    }

    public List<T> sortItems(Comparator<T> comparator) {
        List<T> sortedItems = new ArrayList<>(items.values());
        Collections.sort(sortedItems, comparator);
        return sortedItems;
    }

    // Stream API functions
    public void printItemIds() {
        List<T> itemsList = getAll();
        itemsList.stream().map(item -> item.getId()).forEach(id -> System.out.println(id)); // for each is terminal here
    }

    public void getItemsInLowerCase() {
        List<T> itemsList = getAll();
        List<String> result = itemsList.stream().map(item -> item.getName().toLowerCase()).toList();
        System.out.println(result.toString());
    }

    public void getLengthOfItems() {
        List<T> itemsList = getAll();

        List<Integer> result = itemsList.stream().map(item -> item.getName().length()).toList();

        System.out.println(result.toString());

    }

    public void findItemsPricedAbove1000() {
        List<T> itemsList = getAll();
        List<String> result = itemsList.stream().filter(item -> item.getPrice() > 1000)
                .map(item -> item.getName().toLowerCase()).toList();
        System.out.println(result.toString());
    }

    public boolean checkOutOfStockPresent() {
        List<T> itemsList = getAll();
        boolean result = itemsList.stream().anyMatch(item -> item.getQuantity() == 0);

        return result;
    }

    public boolean verifyPriceValid() {
        List<T> itemsList = getAll();
        boolean result = itemsList.stream().allMatch(item -> item.getPrice() > 0);
        return result;
    }

    public boolean verifyQuantityValid() {
        List<T> itemsList = getAll();
        boolean result = itemsList.stream().noneMatch(item -> item.getQuantity() < 0);
        return result;
    }

    // REDUCE STREAM
    public Integer totalQuantity() {
        List<T> itemsList = getAll();
        // Optional<T> result = itemsList.stream().reduce((x, y) -> x.getQuantity() + y.getQuantity());
        Optional<Integer> result = itemsList.stream().map(item -> item.getQuantity()).reduce((totalSum, quantity) -> totalSum + quantity);
        if(result.isPresent()){
            return result.get();
        }
        return 0;
    }

    public T mostExpensiveItem() {
        List<T> itemsList = getAll();
        Optional<T> result = itemsList.stream().reduce((item1, item2) -> item1.getPrice() > item2.getPrice() ? item1 : item2);
        if(result.isPresent()){
            return result.get();
        }
        return null;
        
    }

    public String concatenateAllNames(){
        List<T> itemsList = getAll();
        Optional<String> result = itemsList.stream().map(item -> item.getName()).reduce((csv, nextName) -> csv + ", " + nextName);
        if(result.isPresent()){
            return result.get();
        }
        return "";
    }
}
