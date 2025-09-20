package com.example.withoutHashMap.operations;
import com.example.withoutHashMap.entity.Item;

public class SortingItem {
    // Sort by Name (Bubble Sort)
    public static void sortByName(Item[] items, int count) {
        for (int i = 0; i < count - 1; i++) {
            for (int j = 0; j < count - i - 1; j++) {
                if (items[j].getItemName().compareToIgnoreCase(items[j + 1].getItemName()) > 0) {
                    Item temp = items[j];
                    items[j] = items[j + 1];
                    items[j + 1] = temp;
                }
            }
        }
    }

    // Sort by Price (Bubble Sort)
    public static void sortByPrice(Item[] items, int count) {
        for (int i = 0; i < count - 1; i++) {
            for (int j = 0; j < count - i - 1; j++) {
                if (items[j].getPrice() > items[j + 1].getPrice()) {
                    Item temp = items[j];
                    items[j] = items[j + 1];
                    items[j + 1] = temp;
                }
            }
        }
    }
}

