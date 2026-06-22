package folder1;

import java.util.ArrayList;
import java.util.Scanner;

public class q3{

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<String> books = new ArrayList<>();

        int choice;

        do {
            System.out.println("\n===== Library Management System =====");
            System.out.println("1. Add Book");
            System.out.println("2. Issue Book");
            System.out.println("3. Return Book");
            System.out.println("4. Display Available Books");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();   // consume newline

            switch (choice) {

                case 1:
                    System.out.print("Enter book name: ");
                    String book = sc.nextLine();

                    books.add(book);
                    System.out.println("Book added successfully.");
                    break;

                case 2:
                    if (books.isEmpty()) {
                        System.out.println("No books available.");
                    } else {
                        System.out.print("Enter book name to issue: ");
                        String issueBook = sc.nextLine();

                        if (books.remove(issueBook)) {
                            System.out.println("Book issued successfully.");
                        } else {
                            System.out.println("Book not found.");
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter returned book name: ");
                    String returnedBook = sc.nextLine();

                    books.add(returnedBook);
                    System.out.println("Book returned successfully.");
                    break;

                case 4:
                    if (books.isEmpty()) {
                        System.out.println("No books available.");
                    } else {
                        System.out.println("\nAvailable Books:");

                        for (String b : books) {
                            System.out.println("- " + b);
                        }
                    }
                    break;

                case 5:
                    System.out.println("Thank you for using the Library System.");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 5);

        sc.close();
    }
}