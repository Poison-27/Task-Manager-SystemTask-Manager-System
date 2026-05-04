import java.time.LocalDate;

public class Task {
    private String title;
    private int priority; // 1 = High, 2 = Medium, 3 = Low
    private boolean completed;
    private LocalDate dueDate;

    public Task(String title, int priority, LocalDate dueDate) {
        this.title = title;
        this.priority = priority;
        this.dueDate = dueDate;
        this.completed = false;
    }

    public Task(String title, int priority, LocalDate dueDate, boolean completed) {
        this.title = title;
        this.priority = priority;
        this.dueDate = dueDate;
        this.completed = completed;
    }

    public String getTitle() {
        return title;
    }

    public int getPriority() {
        return priority;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void markCompleted() {
        completed = true;
    }

    public String getPriorityText() {
        if (priority == 1) return "High";
        if (priority == 2) return "Medium";
        return "Low";
    }

    public String toFileFormat() {
        return title + "," + priority + "," + dueDate + "," + completed;
    }

    @Override
    public String toString() {
        return "[" + getPriorityText() + "] " + title +
                " | Due: " + dueDate +
                " | Status: " + (completed ? "Completed" : "Pending");
    }
}