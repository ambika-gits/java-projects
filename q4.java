package folder1;

import java.util.HashMap;
import java.util.Scanner;

public class q4 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Employee Name -> Net Salary
        HashMap<String, Double> employees = new HashMap<>();

        int choice;

        do {
            System.out.println("\n===== Employee Payroll System =====");
            System.out.println("1. Add Employee");
            System.out.println("2. View Employee Salary");
            System.out.println("3. Display All Employees");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // Consume newline

            switch (choice) {

                case 1:
                    System.out.print("Enter Employee Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Basic Salary: ₹");
                    double basicSalary = sc.nextDouble();

                    System.out.print("Enter Bonus: ₹");
                    double bonus = sc.nextDouble();

                    System.out.print("Enter Deductions: ₹");
                    double deductions = sc.nextDouble();

                    double netSalary = basicSalary + bonus - deductions;

                    employees.put(name, netSalary);

                    System.out.println("Employee added successfully!");
                    System.out.printf("Net Salary of %s: ₹%.2f%n", name, netSalary);
                    break;

                case 2:
                    System.out.print("Enter Employee Name: ");
                    String searchName = sc.nextLine();

                    if (employees.containsKey(searchName)) {
                        System.out.printf("Net Salary: ₹%.2f%n",
                                employees.get(searchName));
                    } else {
                        System.out.println("Employee not found.");
                    }
                    break;

                case 3:
                    if (employees.isEmpty()) {
                        System.out.println("No employee records found.");
                    } else {
                        System.out.println("\n----- Employee Details -----");

                        for (String employeeName : employees.keySet()) {
                            System.out.printf(
                                    "Name: %s | Net Salary: ₹%.2f%n",
                                    employeeName,
                                    employees.get(employeeName)
                            );
                        }
                    }
                    break;

                case 4:
                    System.out.println("Exiting Payroll System...");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 4);

        sc.close();
    }
}
