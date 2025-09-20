package com.example.withoutHashMap;




import com.example.withoutHashMap.entity.Item;
import com.example.withoutHashMap.exception.DuplicateItemFoundException;
import com.example.withoutHashMap.exception.ItemNotFoundException;
import com.example.withoutHashMap.operations.SortingItem;
import com.example.withoutHashMap.service.impl.Orders;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Orders order = new Orders(20); // cart can hold 20 products

        while (true) {
            IO.println("\n==== Flipkart Order System ====");
            IO.println("1. Add Product to Cart");
            IO.println("2. View All Products in Cart");
            IO.println("3. Search Product by Name");
            IO.println("4. Update Product");
            IO.println("5. Delete Product");
            IO.println("6. Sort by Name");
            IO.println("7. Sort by Price");
            IO.println("8. Exit");
            IO.println("Enter your choice: ");

            int choice = -1;
            try {
                choice = sc.nextInt();
                sc.nextLine(); // consume newline
            } catch (InputMismatchException e) {
                IO.println("Invalid input. Please enter a valid number.");
                sc.nextLine(); // clear the invalid input
                continue;
            }

            switch (choice) {
                case 1:
                    try {
                        IO.println("Enter Product ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        IO.println("Enter Product Name: ");
                        String name = sc.nextLine();

                        IO.println("Enter Price: ");
                        double price = sc.nextDouble();
                        sc.nextLine();

                        order.addItem(new Item(id, name, price));
                        IO.println("Product added to cart.");
                    } catch (DuplicateItemFoundException e) {
                        IO.println("Error: The same item is already in the cart.");
                    } catch (InputMismatchException e) {
                        IO.println("Invalid input. Please enter valid input.");
                        sc.nextLine();
                    }
                    break;

                case 2:
                    IO.println("\n---- Cart Items ----");
                    order.viewItems();
                    break;

                case 3:
                    IO.println("Enter product name to search: ");
                    String searchName = sc.nextLine();
                    try {
                        Item found = order.searchItem(searchName);
                        IO.println(found.toString());
                    } catch (ItemNotFoundException e) {
                        IO.println("Error: No items found with this ID or name.");
                    }
                    break;

                case 4:
                    try {
                        IO.println("Enter Product ID to update: ");
                        int updateId = sc.nextInt();
                        sc.nextLine();

                        IO.println("Enter new name: ");
                        String newName = sc.nextLine();

                        IO.println("Enter new price: ");
                        double newPrice = sc.nextDouble();
                        sc.nextLine();

                        order.updateItem(updateId, newName, newPrice);
                        IO.println("Product updated.");
                    } catch (ItemNotFoundException e) {
                        IO.println("Error: No items found with this ID or name.");
                    } catch (InputMismatchException e) {
                        IO.println("Invalid input. Please enter valid input.");
                        sc.nextLine();
                    }
                    break;

                case 5:
                    try {
                        IO.println("Enter Product ID to delete: ");
                        int deleteId = sc.nextInt();
                        sc.nextLine();
                        order.deleteItem(deleteId);
                        IO.println("Product deleted.");
                    } catch (ItemNotFoundException e) {
                        IO.println("Error: No items found with this ID or name.");
                    } catch (InputMismatchException e) {
                        IO.println("Invalid input. Please enter valid input.");
                        sc.nextLine();
                    }
                    break;

                case 6:
                    IO.println("\n---- Cart Sorted by Name ----");
                    Item[] byName = order.getAllItems();
                    SortingItem.sortByName(byName, byName.length);
                    for (Item item : byName) {
                        if (item != null) IO.println(item.toString());
                    }
                    break;

                case 7:
                    IO.println("\n---- Cart Sorted by Price ----");
                    Item[] byPrice = order.getAllItems();
                    SortingItem.sortByPrice(byPrice, byPrice.length);
                    for (Item item : byPrice) {
                        if (item != null) IO.println(item.toString());
                    }
                    break;

                case 8:
                    IO.println("Exiting Flipkart System. Thank you!");
                    sc.close();
                    return;

                default:
                    IO.println("Invalid choice. Please try again.");
            }
        }
    }
}
