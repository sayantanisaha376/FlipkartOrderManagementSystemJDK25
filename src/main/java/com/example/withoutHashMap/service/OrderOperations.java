package com.example.withoutHashMap.service;


import com.example.withoutHashMap.entity.Item;
import com.example.withoutHashMap.exception.DuplicateItemFoundException;
import com.example.withoutHashMap.exception.ItemNotFoundException;

public interface OrderOperations {
    void addItem(Item item) throws DuplicateItemFoundException;
    void viewItems();
    void updateItem(int itemId, String newName, double newPrice) throws ItemNotFoundException;
    void deleteItem(int itemId) throws ItemNotFoundException;
    Item searchItem(String name) throws ItemNotFoundException;
    Item[] getAllItems();
}

