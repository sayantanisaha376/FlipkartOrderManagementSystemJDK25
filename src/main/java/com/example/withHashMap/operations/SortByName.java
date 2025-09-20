package com.example.withHashMap.operations;

import com.example.withHashMap.entity.Item;

public class SortByName implements java.util.Comparator<Item> {
    @Override
    public int compare(Item o1, Item o2) {
        return o1.getItemName().compareToIgnoreCase(o2.getItemName());
    }
}