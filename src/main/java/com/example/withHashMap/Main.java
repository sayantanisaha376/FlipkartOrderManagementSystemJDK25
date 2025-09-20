import com.example.withHashMap.entity.Item;
import com.example.withHashMap.service.impl.Orders;

void main() {
    Orders order = new Orders();
    int choice;
    do {
        IO.println("Welcome to Flipkart Order Management System");
        IO.println("1. Add Item");                   // Add Item option
        IO.println("2. View All Items");
        IO.println("3. Update Item");
        IO.println("4. Delete Item");
        IO.println("5. Search Item by Name");
        IO.println("6. Sort Items by Name");
        IO.println("7. Sort Items by Price");
        IO.println("0. Exit");
        IO.print("Enter choice: ");

        choice = Integer.parseInt(IO.readln()); // Read user choice

        try {
            switch (choice) {
                case 1 -> {
                    IO.print("Enter Item ID: ");
                    int id = Integer.parseInt(IO.readln()); // Read Item ID
                    IO.print("Enter Item Name: ");
                    String name = IO.readln(); // Read Item Name
                    IO.print("Enter Price: ");
                    double price = Double.parseDouble(IO.readln());
                    order.addItem(new Item(id, name, price));
                    IO.println("Item added successfully.");
                }
                case 2 -> {
                    IO.println("--- All Items ---");
                    order.viewItems();
                }
                case 3 -> {
                    IO.print("Enter Item ID to update: ");
                    int uid = Integer.parseInt(IO.readln());
                    IO.print("Enter new Name: ");
                    String nName = IO.readln();
                    IO.print("Enter new Price: ");
                    double nPrice = Double.parseDouble(IO.readln());
                    order.updateItem(uid, nName, nPrice);
                    IO.println("Item updated.");
                }
                case 4 -> {
                    IO.print("Enter Item ID to delete: ");
                    int did = Integer.parseInt(IO.readln());
                    order.deleteItem(did);
                    IO.println("Item deleted.");
                }
                case 5 -> {
                    IO.print("Enter Item Name to search: ");
                    String sName = IO.readln();
                    Item found = order.searchItem(sName);
                    IO.println("Found: " + found);
                }
                case 6 -> {
                    IO.println("--- Items Sorted by Name ---");
                    for (Item item : order.getSortedItemsByName()) {
                        IO.println(item);
                    }
                }
                case 7 -> {
                    IO.println("--- Items Sorted by Price ---");
                    for (Item item : order.getSortedItemsByPrice()) {
                        IO.println(item);
                    }
                }
                case 0 -> IO.println("Exiting.");
                default -> IO.println("Invalid choice.");
            }
        } catch (Exception ex) {                          // Catch and display any exceptions
            IO.println("Error: " + ex.getMessage());
        }
    } while (choice != 0);
}
