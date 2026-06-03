package Projects.ToDoList.controller;

import Projects.ToDoList.exception.DataPersistenceException;
import Projects.ToDoList.exception.TaskNotFoundException;
import Projects.ToDoList.model.Task;
import Projects.ToDoList.model.TaskRepository;
import Projects.ToDoList.view.ConsoleView;

import java.util.List;

/**
 * Control infrastructure orchestrating workflows between CLI interactions and domain mutations.
 */
public class TodoController {
    private final TaskRepository repository;
    private final ConsoleView view;
    private boolean isRunning;

    public TodoController(TaskRepository repository, ConsoleView view) {
        this.repository = repository;
        this.view = view;
        this.isRunning = true;
    }

    public void startApplicationLoop() {
        while (isRunning) {
            view.displayMainMenu();
            String choice = view.getUserInput("Select an option (1-5): ");

            switch (choice) {
                case "1":
                    handleViewTasks();
                    break;
                case "2":
                    handleAddTask();
                    break;
                case "3":
                    handleMarkComplete();
                    break;
                case "4":
                    handleDeleteTask();
                    break;
                case "5":
                    handleExit();
                    break;
                default:
                    view.displayErrorMessage("Invalid entry choice selection. Provide a number between 1 and 5.");
                    break;
            }
        }
    }

    private void handleViewTasks() {
        List<Task> tasks = repository.getAllTasks();
        view.renderTaskList(tasks);
    }

    private void handleAddTask() {
        String title = view.getUserInput("Enter Task Title: ");
        if (title.isEmpty()) {
            view.displayErrorMessage("Validation Failed: Task title cannot be empty.");
            return;
        }

        String description = view.getUserInput("Enter Task Description: ");

        try {
            Task added = repository.addTask(title, description);
            view.displayMessage("\n[Success] Task added successfully with ID: " + added.getId());
        } catch (DataPersistenceException e) {
            view.displayErrorMessage(e.getMessage());
        }
    }

    private void handleMarkComplete() {
        String idInput = view.getUserInput("Enter Task ID to mark complete: ");
        try {
            int id = Integer.parseInt(idInput);
            Task task = repository.findById(id);

            if (task.isCompleted()) {
                view.displayMessage("\n[Info] Task is already flagged as complete.");
                return;
            }

            task.setCompleted(true);
            repository.saveTasks();
            view.displayMessage("\n[Success] Task ID " + id + " updated to status: COMPLETE.");

        } catch (NumberFormatException e) {
            view.displayErrorMessage("Input Error: Task ID must be a structural valid base integer.");
        } catch (TaskNotFoundException | DataPersistenceException e) {
            view.displayErrorMessage(e.getMessage());
        }
    }

    private void handleDeleteTask() {
        String idInput = view.getUserInput("Enter Task ID to delete: ");
        try {
            int id = Integer.parseInt(idInput);
            repository.deleteTask(id);
            view.displayMessage("\n[Success] Task ID " + id + " was deleted from database records.");

        } catch (NumberFormatException e) {
            view.displayErrorMessage("Input Error: Task ID must be a structural valid base integer.");
        } catch (TaskNotFoundException | DataPersistenceException e) {
            view.displayErrorMessage(e.getMessage());
        }
    }

    private void handleExit() {
        this.isRunning = false;
        view.displayMessage("\nExiting System Registry Core. Goodbye.");
    }
}
