import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class TaskList {

    private static final String TASKS_FILE = "tasks.txt";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\nTask List Application");
            System.out.println("1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Exit");

            System.out.print("Enter your choice: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    System.out.print("Enter task: ");
                    String task = scanner.nextLine();
                    addTask(task);
                    break;
                case "2":
                    viewTasks();
                    break;
                case "3":
                    System.out.println("Exiting...");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private static void addTask(String task) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(TASKS_FILE, true))) {
            writer.write(task + "\n");
            System.out.println("Task '" + task + "' added.");
        } catch (IOException e) {
            System.err.println("Error adding task: " + e.getMessage());
        }
    }

    private static void viewTasks() {
        try (BufferedReader reader = new BufferedReader(new FileReader(TASKS_FILE))) {
            List<String> tasks = new ArrayList<>();
            String line;
            while ((line = reader.readLine()) != null) {
                tasks.add(line);
            }

            if (tasks.isEmpty()) {
                System.out.println("No tasks found.");
            } else {
                System.out.println("Tasks:");
                for (int i = 0; i < tasks.size(); i++) {
                    System.out.println((i + 1) + ". " + tasks.get(i));
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("No tasks found.");
        } catch (IOException e) {
            System.err.println("Error viewing tasks: " + e.getMessage());
        }
    }
}