
package service;

import model.Task;
import model.Priority;
import model.TaskStatus;

import java.util.List;
import java.util.ArrayList;
import java.util.Iterator;

import exception.InvalidUserException;
import storage.DataStorage;

public class TaskService {

    private List<Task> taskList = new ArrayList<>();

    private UserService userService;

    private static final String FILE_NAME = "tasks.dat";

    // Constructor: Load tasks when service is created
    @SuppressWarnings("unchecked")
    public TaskService(UserService userService) {
        this.userService = userService;

        List<Task> savedTasks =
            (List<Task>) DataStorage.loadData(FILE_NAME);

        if (savedTasks != null) {
            taskList = savedTasks;
        }
    }

    // 1. Create Task
    public Task createTask(int taskId, int userId, String title,
                           String description, Priority priority,
                           TaskStatus status) {

        userService.findUserById(userId);

        for (Task task : taskList) {
            if (task.getTaskId() == taskId) {
                throw new InvalidUserException(
                    "Task ID already exists: " + taskId
                );
            }
        }

        Task task = new Task(
            taskId, userId, title, description, priority, status
        );

        taskList.add(task);

        DataStorage.saveData(taskList, FILE_NAME);

        return task;
    }

    // 2. Find Task
    public Task findTaskById(int taskId) {
        for (Task task : taskList) {
            if (task.getTaskId() == taskId) {
                return task;
            }
        }

        throw new InvalidUserException(
            "Task with ID " + taskId + " does not exist"
        );
    }

    // 3. Find Tasks By User ID
    public List<Task> findTasksByUserId(int userId) {
        List<Task> userTasks = new ArrayList<>();

        for (Task task : taskList) {
            if (task.getUserId() == userId) {
                userTasks.add(task);
            }
        }

        return userTasks;
    }

    // 4. Update Task
    public Task updateTask(int taskId, String title, String description) {
        for (Task task : taskList) {
            if (task.getTaskId() == taskId) {
                task.setTitle(title);
                task.setDescription(description);

                DataStorage.saveData(taskList, FILE_NAME);

                return task;
            }
        }

        throw new InvalidUserException(
            "Cannot update. Task with ID " + taskId + " does not exist"
        );
    }

    // 5. Update Task Status
    public Task updateTaskStatus(int taskId, TaskStatus status) {
        for (Task task : taskList) {
            if (task.getTaskId() == taskId) {
                task.setStatus(status);

                DataStorage.saveData(taskList, FILE_NAME);

                return task;
            }
        }

        throw new InvalidUserException(
            "Cannot update status. Task with ID " + taskId + " does not exist"
        );
    }

    // 6. Delete Task
    public boolean deleteTask(int taskId) {
        Iterator<Task> iterator = taskList.iterator();

        while (iterator.hasNext()) {
            Task task = iterator.next();

            if (task.getTaskId() == taskId) {
                iterator.remove();

                DataStorage.saveData(taskList, FILE_NAME);

                return true;
            }
        }

        return false;
    }

    // 7. Get All Tasks
    public List<Task> getAllTasks() {
        return new ArrayList<>(taskList);
    }

    // 8. Check whether a user has assigned tasks
    public boolean hasTasksForUser(int userId) {
        for (Task task : taskList) {
            if (task.getUserId() == userId) {
                return true;
            }
        }

        return false;
    }
}
