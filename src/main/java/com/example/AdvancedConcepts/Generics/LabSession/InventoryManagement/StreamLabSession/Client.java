package com.example.AdvancedConcepts.Generics.LabSession.InventoryManagement.StreamLabSession;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.example.AdvancedConcepts.Generics.LabSession.InventoryManagement.Electronics;
import com.example.AdvancedConcepts.Generics.LabSession.InventoryManagement.Inventory;
import com.example.AdvancedConcepts.Generics.LabSession.InventoryManagement.Item;

public class Client {
    public static void main(String[] args) {
        Map<String, Item> itemsMap = new HashMap<>();
        itemsMap.put("item1", new Electronics("E1", 100.2, 2, "id-elec"));

        Inventory inventory = new Inventory<>(itemsMap);

        inventory.getItemsInLowerCase();
    }

}
