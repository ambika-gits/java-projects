package folder1;
import java.util.ArrayList;
import java.util.Scanner;

public class q10 {   // to do list

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<String> tasks = new ArrayList<>();
        ArrayList<Boolean> completed = new ArrayList<>();

        int choice;

        do {
            System.out.println("\n===== TO-DO LIST APPLICATION =====");
            System.out.println("1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Mark Task as Completed");
            System.out.println("4. Remove Task");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // Consume newline

            switch (choice) {

                case 1:
                    System.out.print("Enter task: ");
                    String task = sc.nextLine();

                    tasks.add(task);
                    completed.add(false);

                    System.out.println("Task added successfully.");
                    break;

                case 2:
                    if (tasks.isEmpty()) {
                        System.out.println("No tasks available.");
                    } else {
                        System.out.println("\n----- Your Tasks -----");

                        for (int i = 0; i < tasks.size(); i++) {

                            String status = completed.get(i)
                                    ? "[Completed]"
                                    : "[Pending]";

                            System.out.println(
                                    (i + 1) + ". " +
                                    tasks.get(i) + " " +
                                    status
                            );
                        }
                    }
                    break;

                case 3:
                    if (tasks.isEmpty()) {
                        System.out.println("No tasks available.");
                    } else {

                        System.out.print("Enter task number to mark as completed: ");
                        int taskNumber = sc.nextInt();

                        if (taskNumber >= 1 && taskNumber <= tasks.size()) {

                            completed.set(taskNumber - 1, true);

                            System.out.println("Task marked as completed.");

                        } else {
                            System.out.println("Invalid task number.");
                        }
                    }
                    break;

                case 4:
                    if (tasks.isEmpty()) {
                        System.out.println("No tasks available.");
                    } else {

                        System.out.print("Enter task number to remove: ");
                        int removeTask = sc.nextInt();

                        if (removeTask >= 1 && removeTask <= tasks.size()) {

                            tasks.remove(removeTask - 1);
                            completed.remove(removeTask - 1);

                            System.out.println("Task removed successfully.");

                        } else {
                            System.out.println("Invalid task number.");
                        }
                    }
                    break;

                case 5:
                    System.out.println("Thank you for using To-Do List!");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 5);

        sc.close();
    }
}

