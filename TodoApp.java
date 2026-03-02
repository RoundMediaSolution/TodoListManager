// TodoApp.java
import java.util.Scanner; // For reading user input from the console

public class TodoApp {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        TodoListManager manager = new TodoListManager(); // Initialize our task manager

        int choice;
        do {
            printMenu();
            System.out.print("Enter your choice: ");
            try {
                choice = Integer.parseInt(scanner.nextLine()); // Read choice as integer

                switch (choice) {
                    case 1: // Add Task
                        System.out.print("Enter task description: ");
                        String description = scanner.nextLine();
                        if (!description.trim().isEmpty()) { // Basic validation
                            manager.addTask(description);
                        } else {
                            System.out.println("Task description cannot be empty.");
                        }
                        break;
                    case 2: // View Tasks
                        manager.viewTasks();
                        break;
                    case 3: // Mark Task Complete
                        System.out.print("Enter the number of the task to mark complete: ");
                        int completeTaskNum = Integer.parseInt(scanner.nextLine());
                        manager.markTaskComplete(completeTaskNum);
                        break;
                    case 4: // Delete Task
                        System.out.print("Enter the number of the task to delete: ");
                        int deleteTaskNum = Integer.parseInt(scanner.nextLine());
                        manager.deleteTask(deleteTaskNum);
                        break;
                    case 5: // Exit
                        System.out.println("Exiting To-Do List Manager. Goodbye!");
                        break;
                    default:
                        System.out.println("Invalid choice. Please enter a number between 1 and 5.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
                choice = 0; // Set choice to 0 to loop again
            } catch (Exception e) {
                System.out.println("An unexpected error occurred: " + e.getMessage());
                choice = 0;
            }
            System.out.println(); // Add a blank line for better readability
        } while (choice != 5);

        scanner.close(); // Close the scanner to prevent resource leaks
    }

    private static void printMenu() {
        System.out.println("--- To-Do List Application ---");
        System.out.println("1. Add Task");
        System.out.println("2. View Tasks");
        System.out.println("3. Mark Task Complete");
        System.out.println("4. Delete Task");
        System.out.println("5. Exit");
        System.out.println("------------------------------");
    }
}