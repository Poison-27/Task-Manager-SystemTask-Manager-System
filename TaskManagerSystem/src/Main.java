import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        TaskManager manager = new TaskManager();

        int choice;

        do {
            System.out.println("\n===== Task Manager System =====");
            System.out.println("1. Add Task");
            System.out.println("2. Show Tasks");
            System.out.println("3. Mark Task as Completed");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter task title: ");
                    String title = input.nextLine();

                    System.out.print("Enter priority (1 = High, 2 = Medium, 3 = Low): ");
                    int priority = input.nextInt();
                    input.nextLine();

                    System.out.print("Enter due date (YYYY-MM-DD): ");
                    String dateInput = input.nextLine();
                    LocalDate dueDate = LocalDate.parse(dateInput);

                    manager.addTask(title, priority, dueDate);
                    break;

                case 2:
                    manager.showTasks();
                    break;

                case 3:
                    System.out.print("Enter task title to complete: ");
                    String completedTitle = input.nextLine();

                    manager.completeTask(completedTitle);
                    break;

                case 4:
                    manager.saveToFile();
                    System.out.println("Tasks saved. Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 4);

        input.close();
    }
}