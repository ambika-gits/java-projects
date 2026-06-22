package folder1;

import java.util.HashMap;
import java.util.Scanner;

public class q9{

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        HashMap<String, String> contacts = new HashMap<>();

        int choice;

        do {
            System.out.println("\n===== Contact Management System =====");
            System.out.println("1. Add Contact");
            System.out.println("2. Search Contact");
            System.out.println("3. Delete Contact");
            System.out.println("4. Display All Contacts");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // Consume newline

            switch (choice) {

                case 1:
                    System.out.print("Enter contact name: ");
                    String name = sc.nextLine();

                    if (contacts.containsKey(name)) {
                        System.out.println("Contact already exists.");
                    } else {
                        System.out.print("Enter phone number: ");
                        String phone = sc.nextLine();

                        contacts.put(name, phone);
                        System.out.println("Contact added successfully.");
                    }
                    break;

                case 2:
                    System.out.print("Enter contact name to search: ");
                    String searchName = sc.nextLine();

                    if (contacts.containsKey(searchName)) {
                        System.out.println("Name : " + searchName);
                        System.out.println("Phone: " + contacts.get(searchName));
                    } else {
                        System.out.println("Contact not found.");
                    }
                    break;

                case 3:
                    System.out.print("Enter contact name to delete: ");
                    String deleteName = sc.nextLine();

                    if (contacts.remove(deleteName) != null) {
                        System.out.println("Contact deleted successfully.");
                    } else {
                        System.out.println("Contact not found.");
                    }
                    break;

                case 4:
                    if (contacts.isEmpty()) {
                        System.out.println("No contacts found.");
                    } else {
                        System.out.println("\n----- Contact List -----");

                        for (String contactName : contacts.keySet()) {
                            System.out.println(
                                    "Name : " + contactName +
                                    " | Phone : " + contacts.get(contactName)
                            );
                        }
                    }
                    break;

                case 5:
                    System.out.println("Exiting Contact Management System...");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 5);

        sc.close();
    }
}