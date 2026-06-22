package folder1;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class q5 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double balance = 5000.0;   // Initial balance

        // Queue to store transaction history
        Queue<String> transactions = new LinkedList<>();

        int choice;

        do {
            System.out.println("\n===== ATM Simulation =====");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. View Transaction History");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.printf("Current Balance: ₹%.2f%n", balance);
                    break;

                case 2:
                    System.out.print("Enter amount to deposit: ₹");
                    double deposit = sc.nextDouble();

                    if (deposit > 0) {
                        balance += deposit;
                        transactions.offer("Deposited ₹" + deposit);
                        System.out.println("Deposit successful.");
                    } else {
                        System.out.println("Invalid amount.");
                    }
                    break;

                case 3:
                    System.out.print("Enter amount to withdraw: ₹");
                    double withdraw = sc.nextDouble();

                    if (withdraw <= 0) {
                        System.out.println("Invalid amount.");
                    } else if (withdraw > balance) {
                        System.out.println("Insufficient balance.");
                    } else {
                        balance -= withdraw;
                        transactions.offer("Withdrawn ₹" + withdraw);
                        System.out.println("Withdrawal successful.");
                    }
                    break;

                case 4:
                    if (transactions.isEmpty()) {
                        System.out.println("No transactions found.");
                    } else {
                        System.out.println("\nRecent Transactions:");

                        for (String transaction : transactions) {
                            System.out.println("- " + transaction);
                        }
                    }
                    break;

                case 5:
                    System.out.println("Thank you for using the ATM!");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 5);

        sc.close();
    }
}