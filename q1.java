package folder1;

import java.util.ArrayList;
import java.util.Scanner;

class Student {
    private String name;
    private int marks;
    private char grade;

    // Constructor
    public Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
        this.grade = calculateGrade(marks);
    }

    // Calculate grade
    private char calculateGrade(int marks) {
        if (marks >= 90) {
            return 'A';
        } else if (marks >= 80) {
            return 'B';
        } else if (marks >= 70) {
            return 'C';
        } else if (marks >= 60) {
            return 'D';
        } else {
            return 'F';
        }
    }

    // Getters
    public String getName() {
        return name;
    }

    public int getMarks() {
        return marks;
    }

    public char getGrade() {
        return grade;
    }

    // Display student details
    public void displayStudent() {
        System.out.println("Name   : " + name);
        System.out.println("Marks  : " + marks);
        System.out.println("Grade  : " + grade);
        System.out.println("----------------------");
    }
}

public class q1 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        int choice;

        do {
            System.out.println("\n===== Student Grade Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Show Class Average");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {

                case 1:
                    System.out.print("Enter student name: ");
                    String name = sc.nextLine();

                    int marks;
                    while (true) {
                        System.out.print("Enter marks (0-100): ");
                        marks = sc.nextInt();

                        if (marks >= 0 && marks <= 100) {
                            break;
                        } else {
                            System.out.println("Invalid marks! Please enter between 0 and 100.");
                        }
                    }

                    students.add(new Student(name, marks));
                    System.out.println("Student added successfully!");
                    break;

                case 2:
                    if (students.isEmpty()) {
                        System.out.println("No student records found.");
                    } else {
                        System.out.println("\n----- Student Records -----");

                        for (Student student : students) {
                            student.displayStudent();
                        }
                    }
                    break;

                case 3:
                    if (students.isEmpty()) {
                        System.out.println("No records available to calculate average.");
                    } else {
                        int total = 0;

                        for (Student student : students) {
                            total += student.getMarks();
                        }

                        double average = (double) total / students.size();

                        System.out.printf("Class Average Marks: %.2f%n", average);
                    }
                    break;

                case 4:
                    System.out.println("Thank you for using the system!");
                    break;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }

        } while (choice != 4);

        sc.close();
    }
}
