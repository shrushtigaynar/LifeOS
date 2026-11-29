
import java.util.List;
import java.util.Scanner;

import exception.InvalidUserException;
import model.User;
import model.Task;
import model.Priority;
import model.TaskStatus;

import service.UserService;
import service.TaskService;

public class Main {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        UserService userService = new UserService();
        TaskService taskService = new TaskService(userService);

        System.out.println("================================");
        System.out.println("       WELCOME TO LIFEOS");
        System.out.println("  Personal Task Management System");
        System.out.println("================================");

        boolean running = true;

        while (running) {

            System.out.println("\n========== LIFEOS MENU ==========");
            System.out.println("1.  Create User");
            System.out.println("2.  View All Users");
            System.out.println("3.  Find User");
            System.out.println("4.  Update User");
            System.out.println("5.  Delete User");
            System.out.println("--------------------------------");
            System.out.println("6.  Create Task");
            System.out.println("7.  View All Tasks");
            System.out.println("8.  Find Task");
            System.out.println("9.  Update Task Details");
            System.out.println("10. Update Task Status");
            System.out.println("11. Delete Task");
            System.out.println("12. View Tasks By User");
            System.out.println("--------------------------------");
            System.out.println("0.  Exit");
            System.out.println("================================");

            int choice = readInt("Enter your choice: ");

            try {

                switch (choice) {

                    // CREATE USER
                    case 1: {
                        int id = readInt("Enter User ID: ");

                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Email: ");
                        String email = sc.nextLine();

                        User user = userService.createUser(id, name, email);

                        System.out.println("User created: " + user.getName());
                        break;
                    }

                    // VIEW ALL USERS
                    case 2: {
                        List<User> users = userService.getAllUsers();

                        if (users.isEmpty()) {
                            System.out.println("No users found.");
                        } else {
                            for (User user : users) {
                                System.out.println(
                                    user.getId() + " | " +
                                    user.getName() + " | " +
                                    user.getEmail()
                                );
                            }
                        }
                        break;
                    }

                    // FIND USER
                    case 3: {
                        int id = readInt("Enter User ID: ");

                        User user = userService.findUserById(id);

                        System.out.println(
                            user.getId() + " | " +
                            user.getName() + " | " +
                            user.getEmail()
                        );
                        break;
                    }

                    // UPDATE USER
                    case 4: {
                        int id = readInt("Enter User ID: ");

                        System.out.print("Enter New Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter New Email: ");
                        String email = sc.nextLine();

                        User user = userService.updateUser(id, name, email);

                        System.out.println("User updated: " + user.getName());
                        break;
                    }

                    // DELETE USER
                    case 5: {
                        int id = readInt("Enter User ID: ");

                        if (taskService.hasTasksForUser(id)) {

                            System.out.println(
                                "Cannot delete user. Please delete their tasks first."
                            );

                        } else {

                            boolean deleted = userService.deleteUser(id);

                            if (deleted) {
                                System.out.println("User deleted successfully.");
                            } else {
                                System.out.println("User not found.");
                            }
                        }

                        break;
                    }

                    // CREATE TASK
                    case 6: {
                        int taskId = readInt("Enter Task ID: ");
                        int userId = readInt("Enter Assigned User ID: ");

                        System.out.print("Enter Task Title: ");
                        String title = sc.nextLine();

                        System.out.print("Enter Description: ");
                        String description = sc.nextLine();

                        Priority priority = readPriority();
                        TaskStatus status = readTaskStatus();

                        Task task = taskService.createTask(
                            taskId, userId, title,
                            description, priority, status
                        );

                        System.out.println("Task created: " + task.getTitle());
                        break;
                    }

                    // VIEW ALL TASKS
                    case 7: {
                        List<Task> tasks = taskService.getAllTasks();

                        if (tasks.isEmpty()) {
                            System.out.println("No tasks found.");
                        } else {
                            for (Task task : tasks) {
                                System.out.println(
                                    task.getTaskId() + " | " +
                                    task.getTitle() + " | " +
                                    task.getPriority() + " | " +
                                    task.getStatus() + " | User ID: " +
                                    task.getUserId()
                                );
                            }
                        }
                        break;
                    }

                    // FIND TASK
                    case 8: {
                        int id = readInt("Enter Task ID: ");

                        Task task = taskService.findTaskById(id);

                        System.out.println("Task: " + task.getTitle());
                        System.out.println("Description: " + task.getDescription());
                        System.out.println("Priority: " + task.getPriority());
                        System.out.println("Status: " + task.getStatus());
                        break;
                    }

                    // UPDATE TASK DETAILS
                    case 9: {
                        int id = readInt("Enter Task ID: ");

                        System.out.print("Enter New Title: ");
                        String title = sc.nextLine();

                        System.out.print("Enter New Description: ");
                        String description = sc.nextLine();

                        Task task = taskService.updateTask(
                            id, title, description
                        );

                        System.out.println("Task updated: " + task.getTitle());
                        break;
                    }

                    // UPDATE TASK STATUS
                    case 10: {
                        int id = readInt("Enter Task ID: ");

                        TaskStatus status = readTaskStatus();

                        Task task = taskService.updateTaskStatus(id, status);

                        System.out.println("New Status: " + task.getStatus());
                        break;
                    }

                    // DELETE TASK
                    case 11: {
                        int id = readInt("Enter Task ID: ");

                        boolean deleted = taskService.deleteTask(id);

                        if (deleted) {
                            System.out.println("Task deleted successfully.");
                        } else {
                            System.out.println("Task not found.");
                        }
                        break;
                    }

                    // VIEW TASKS BY USER
                    case 12: {
                        int userId = readInt("Enter User ID: ");

                        User user = userService.findUserById(userId);

                        List<Task> tasks =
                            taskService.findTasksByUserId(userId);

                        System.out.println(
                            "Tasks assigned to " + user.getName() + ":"
                        );

                        if (tasks.isEmpty()) {
                            System.out.println("No tasks assigned.");
                        } else {
                            for (Task task : tasks) {
                                System.out.println(
                                    task.getTaskId() + " - " +
                                    task.getTitle()
                                );
                            }
                        }
                        break;
                    }

                    // EXIT
                    case 0: {
                        running = false;
                        System.out.println("Thank you for using LifeOS!");
                        break;
                    }

                    default:
                        System.out.println("Invalid choice. Please try again.");
                }

            } catch (InvalidUserException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        sc.close();

        System.out.println("LifeOS execution ended.");
    }

    // Read integer input safely
    public static int readInt(String message) {

        while (true) {
            System.out.print(message);

            try {
                int value = Integer.parseInt(sc.nextLine().trim());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    // Read task priority
    public static Priority readPriority() {

        while (true) {
            System.out.print("Enter Priority (LOW, MEDIUM, HIGH): ");

            try {
                return Priority.valueOf(
                    sc.nextLine().trim().toUpperCase()
                );
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid priority. Try again.");
            }
        }
    }

    // Read task status
    public static TaskStatus readTaskStatus() {

        while (true) {
            System.out.print("Enter Status (TODO, IN_PROGRESS, COMPLETED): ");

            try {
                return TaskStatus.valueOf(
                    sc.nextLine().trim().toUpperCase()
                );
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid status. Try again.");
            }
        }
    }
}
