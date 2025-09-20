package com.example.withHashMap.service;


import com.example.withHashMap.entity.Item;
import com.example.withHashMap.exception.DuplicateItemFoundException;
import com.example.withHashMap.exception.ItemNotFoundException;

public interface OrderOperations {
    void addItem(Item item) throws DuplicateItemFoundException;
    void viewItems();
    void updateItem(int itemId, String newName, double newPrice) throws ItemNotFoundException;
    void deleteItem(int itemId) throws ItemNotFoundException;
    Item searchItem(String name) throws ItemNotFoundException;
    java.util.Set<Item> getAllItems();
}