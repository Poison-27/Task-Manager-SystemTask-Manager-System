import java.time.LocalDate;
import java.util.PriorityQueue;
import java.io.*;

public class TaskManager {
    private PriorityQueue<Task> tasks;
    private final String FILE_NAME = "tasks.txt";

    public TaskManager() {
        tasks = new PriorityQueue<>((t1, t2) -> {
            if (t1.getPriority() != t2.getPriority()) {
                return t1.getPriority() - t2.getPriority();
            }
            return t1.getDueDate().compareTo(t2.getDueDate());
        });

        loadFromFile(); 
    }

    public void addTask(String title, int priority, LocalDate dueDate) {
        Task task = new Task(title, priority, dueDate);
        tasks.add(task);
        System.out.println("Task added successfully.");
    }

    public void showTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks available.");
            return;
        }

        PriorityQueue<Task> copy = new PriorityQueue<>(tasks);

        System.out.println("\n--- Task List ---");
        while (!copy.isEmpty()) {
            System.out.println(copy.poll());
        }
    }

    public void completeTask(String title) {
        boolean found = false;

        for (Task task : tasks) {
            if (task.getTitle().equalsIgnoreCase(title)) {
                task.markCompleted();
                found = true;
                System.out.println("Task marked as completed.");
                break;
            }
        }

        if (!found) {
            System.out.println("Task not found.");
        }
    }

    public void saveToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Task task : tasks) {
                writer.write(task.toFileFormat());
                writer.newLine();
            }
            System.out.println("Tasks saved to file.");
        } catch (IOException e) {
            System.out.println("Error saving tasks.");
        }
    }

    public void loadFromFile() {
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");

                String title = parts[0];
                int priority = Integer.parseInt(parts[1]);
                LocalDate dueDate = LocalDate.parse(parts[2]);
                boolean completed = Boolean.parseBoolean(parts[3]);

                tasks.add(new Task(title, priority, dueDate, completed));
            }

            System.out.println("Tasks loaded from file.");
        } catch (IOException e) {
            System.out.println("No previous tasks found.");
        }
    }
}