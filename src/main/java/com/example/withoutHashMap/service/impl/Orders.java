package com.example.withoutHashMap.service.impl;


import com.example.withoutHashMap.entity.Item;
import com.example.withoutHashMap.exception.DuplicateItemFoundException;
import com.example.withoutHashMap.exception.ItemNotFoundException;
import com.example.withoutHashMap.service.OrderOperations;

public class Orders implements OrderOperations {

    private Item[] items;
    private int count;

    public Orders(int capacity) {
        items = new Item[capacity];
        count = 0;
    }

    @Override
    public void addItem(Item item) throws DuplicateItemFoundException {
        for (int i = 0; i < count; i++) {
            if (items[i].equals(item)) {
                throw new DuplicateItemFoundException("Item with ID " + item.getItemId() + " already exists!");
            }
        }
        if (count == items.length) {
            IO.println("Order is full, cannot add more items.");
            return;
        }
        items[count++] = item;
    }

    @Override
    public void viewItems() {
        if (count == 0) {
            IO.println("No items in the order.");
        } else {
            for (int i = 0; i < count; i++) {
                IO.println(items[i].toString());
            }
        }
    }

    @Override
    public void updateItem(int itemId, String newName, double newPrice) throws ItemNotFoundException {
        for (int i = 0; i < count; i++) {
            if (items[i].getItemId() == itemId) {
                items[i].setItemName(newName);
                items[i].setPrice(newPrice);
                return;
            }
        }
        throw new ItemNotFoundException("Item not found with ID: " + itemId);
    }

    @Override
    public void deleteItem(int itemId) throws ItemNotFoundException {
        for (int i = 0; i < count; i++) {
            if (items[i].getItemId() == itemId) {
                for (int j = i; j < count - 1; j++) {
                    items[j] = items[j + 1];
                }
                items[--count] = null;
                return;
            }
        }
        throw new ItemNotFoundException("Item not found with ID: " + itemId);
    }

    @Override
    public Item searchItem(String name) throws ItemNotFoundException {
        for (int i = 0; i < count; i++) {
            if (items[i].getItemName().equalsIgnoreCase(name)) {
                return items[i];
            }
        }
        throw new ItemNotFoundException("Item not found with name: " + name);
    }

    @Override
    public Item[] getAllItems() {
        Item[] result = new Item[count];
        for (int i = 0; i < count; i++) {
            result[i] = items[i];
        }
        return result;
    }
}
