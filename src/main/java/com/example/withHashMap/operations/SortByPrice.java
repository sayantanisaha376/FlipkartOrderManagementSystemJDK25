package com.example.withHashMap.operations;

import com.example.withHashMap.entity.Item;

public class SortByPrice implements java.util.Comparator<Item> {
    @Override
    public int compare(Item o1, Item o2) {
        return Double.compare(o1.getPrice(), o2.getPrice());
    }
}