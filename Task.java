// Task.java
import java.io.Serializable; // Needed if we want to save/load objects directly

public class Task implements Serializable {
    private static final long serialVersionUID = 1L; // For serialization
    private String description;
    private boolean isComplete;

    public Task(String description) {
        this.description = description;
        this.isComplete = false; // New tasks are incomplete by default
    }

    // Getters
    public String getDescription() {
        return description;
    }

    public boolean isComplete() {
        return isComplete;
    }

    // Setter for completion status
    public void markComplete() {
        this.isComplete = true;
    }

    public void markIncomplete() { // Optional: if you want to unmark a task
        this.isComplete = false;
    }

    // Override toString for easy printing
    @Override
    public String toString() {
        return (isComplete ? "[X] " : "[ ] ") + description;
    }
}