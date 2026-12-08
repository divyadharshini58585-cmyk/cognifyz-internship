import java.util.ArrayList;
import java.util.Scanner;

class Task {
    int id;
    String name;

    Task(int id, String name) {
        this.id = id;
        this.name = name;
    }
}

public class TaskManager {

    static ArrayList<Task> tasks = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== TASK MANAGER =====");
            System.out.println("1. Create Task");
            System.out.println("2. Read Tasks");
            System.out.println("3. Update Task");
            System.out.println("4. Delete Task");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    createTask();
                    break;

                case 2:
                    readTasks();
                    break;

                case 3:
                    updateTask();
                    break;

                case 4:
                    deleteTask();
                    break;

                case 5:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);
    }

    static void createTask() {

        System.out.print("Enter task ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter task name: ");
        String name = sc.nextLine();

        tasks.add(new Task(id, name));

        System.out.println("Task created successfully!");
    }

    static void readTasks() {

        if (tasks.isEmpty()) {
            System.out.println("No tasks available.");
            return;
        }

        System.out.println("\n----- TASKS -----");

        for (Task task : tasks) {
            System.out.println("ID: " + task.id +
                               " | Task: " + task.name);
        }
    }

    static void updateTask() {

        System.out.print("Enter task ID to update: ");
        int id = sc.nextInt();
        sc.nextLine();

        for (Task task : tasks) {

            if (task.id == id) {

                System.out.print("Enter new task name: ");
                task.name = sc.nextLine();

                System.out.println("Task updated successfully!");
                return;
            }
        }

        System.out.println("Task not found.");
    }

    static void deleteTask() {

        System.out.print("Enter task ID to delete: ");
        int id = sc.nextInt();

        for (Task task : tasks) {

            if (task.id == id) {

                tasks.remove(task);

                System.out.println("Task deleted successfully!");
                return;
            }
        }

        System.out.println("Task not found.");
    }
}