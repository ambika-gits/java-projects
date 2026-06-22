package folder1;

import java.util.HashMap;
import java.util.Scanner;

public class q7 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        HashMap<String, Integer> inventory = new HashMap<>();

        int choice;

        do {
            System.out.println("\n===== Inventory Management System =====");
            System.out.println("1. Add Product");
            System.out.println("2. Update Product Quantity");
            System.out.println("3. Remove Product");
            System.out.println("4. Search Product");
            System.out.println("5. Display All Products");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter product name: ");
                    String product = sc.nextLine();

                    System.out.print("Enter quantity: ");
                    int quantity = sc.nextInt();

                    inventory.put(product, quantity);

                    System.out.println("Product added successfully.");
                    break;

                case 2:
                    System.out.print("Enter product name to update: ");
                    String updateProduct = sc.nextLine();

                    if (inventory.containsKey(updateProduct)) {

                        System.out.print("Enter new quantity: ");
                        int newQuantity = sc.nextInt();

                        inventory.put(updateProduct, newQuantity);

                        System.out.println("Quantity updated successfully.");

                    } else {
                        System.out.println("Product not found.");
                    }
                    break;

                case 3:
                    System.out.print("Enter product name to remove: ");
                    String removeProduct = sc.nextLine();

                    if (inventory.remove(removeProduct) != null) {
                        System.out.println("Product removed successfully.");
                    } else {
                        System.out.println("Product not found.");
                    }
                    break;

                case 4:
                    System.out.print("Enter product name to search: ");
                    String searchProduct = sc.nextLine();

                    if (inventory.containsKey(searchProduct)) {

                        System.out.println("Product: " + searchProduct);
                        System.out.println("Quantity: "
                                + inventory.get(searchProduct));

                    } else {
                        System.out.println("Product not found.");
                    }
                    break;

                case 5:
                    if (inventory.isEmpty()) {

                        System.out.println("Inventory is empty.");

                    } else {

                        System.out.println("\n----- Inventory -----");

                        for (String item : inventory.keySet()) {

                            System.out.println(
                                    "Product: " + item
                                            + " | Quantity: "
                                            + inventory.get(item)
                            );
                        }
                    }
                    break;

                case 6:
                    System.out.println("Exiting Inventory System...");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 6);

        sc.close();
    }
}