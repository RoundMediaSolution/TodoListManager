// TodoListManager.java
import java.util.ArrayList;
import java.util.List;
import java.io.*; // For file I/O operations (saving/loading)

public class TodoListManager {
    private List<Task> tasks;
    private final String FILENAME = "tasks.ser"; // File to save/load tasks

    public TodoListManager() {
        tasks = new ArrayList<>();
        loadTasks(); // Load tasks when the manager is initialized
    }

    // 1. Add a new task
    public void addTask(String description) {
        tasks.add(new Task(description));
        System.out.println("Task added: \"" + description + "\"");
        saveTasks(); // Save changes immediately
    }

    // 2. View all tasks
    public void viewTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks in the list.");
            return;
        }
        System.out.println("\n--- Your To-Do List ---");
        for (int i = 0; i < tasks.size(); i++) {
            System.out.println((i + 1) + ". " + tasks.get(i));
        }
        System.out.println("-----------------------\n");
    }

    // 3. Mark a task as complete
    public void markTaskComplete(int taskNumber) {
        if (isValidTaskNumber(taskNumber)) {
            Task task = tasks.get(taskNumber - 1);
            if (!task.isComplete()) {
                task.markComplete();
                System.out.println("Task \"" + task.getDescription() + "\" marked as complete.");
                saveTasks(); // Save changes
            } else {
                System.out.println("Task \"" + task.getDescription() + "\" is already complete.");
            }
        } else {
            System.out.println("Invalid task number.");
        }
    }

    // 4. Delete a task
    public void deleteTask(int taskNumber) {
        if (isValidTaskNumber(taskNumber)) {
            Task removedTask = tasks.remove(taskNumber - 1);
            System.out.println("Task \"" + removedTask.getDescription() + "\" deleted.");
            saveTasks(); // Save changes
        } else {
            System.out.println("Invalid task number.");
        }
    }

    // Helper method to check if a task number is valid
    private boolean isValidTaskNumber(int taskNumber) {
        return taskNumber > 0 && taskNumber <= tasks.size();
    }

    // --- Persistence Methods ---

    // Save tasks to a file using Serialization
    @SuppressWarnings("unchecked") // Suppress warning for type cast
    private void saveTasks() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILENAME))) {
            oos.writeObject(tasks);
            // System.out.println("Tasks saved successfully."); // Can uncomment for debugging
        } catch (IOException e) {
            System.err.println("Error saving tasks: " + e.getMessage());
        }
    }

    // Load tasks from a file using Deserialization
    private void loadTasks() {
        File file = new File(FILENAME);
        if (file.exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILENAME))) {
                tasks = (List<Task>) ois.readObject();
                // System.out.println("Tasks loaded successfully."); // Can uncomment for debugging
            } catch (FileNotFoundException e) {
                // This case should ideally be handled by file.exists(), but good for robustness
                System.err.println("No saved tasks found. Starting with an empty list.");
            } catch (IOException e) {
                System.err.println("Error loading tasks: " + e.getMessage());
            } catch (ClassNotFoundException e) {
                System.err.println("Error: Task class not found during loading. " + e.getMessage());
            }
        } else {
            System.out.println("No previous tasks found. Starting with an empty list.");
        }
    }
}