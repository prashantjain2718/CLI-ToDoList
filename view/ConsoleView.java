package Projects.ToDoList.view;

import Projects.ToDoList.model.Task;

import java.util.List;
import java.util.Scanner;

/**
 * Presentation layer responsible for command line interaction structures and plain text outputs.
 */
public class ConsoleView {
    private final Scanner scanner;

    public ConsoleView() {
        this.scanner = new Scanner(System.in);
    }

    public void displayMainMenu() {
        System.out.println("\n==================================");
        System.out.println("      ENTERPRISE TO-DO CLI        ");
        System.out.println("==================================");
        System.out.println("1. View All Tasks");
        System.out.println("2. Add New Task");
        System.out.println("3. Mark Task as Complete");
        System.out.println("4. Delete a Task");
        System.out.println("5. Exit Application");
        System.out.println("==================================");
    }

    public String getUserInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    public void renderTaskList(List<Task> tasks) {
        if (tasks.isEmpty()) {
            System.out.println("\n[Info] Your to-do list is currently empty.");
            return;
        }

        System.out.println("\n--------------------------------------------------------------------------------");
        System.out.printf("%-6s | %-10s | %-20s | %-35s\n", "ID", "STATUS", "TITLE", "DESCRIPTION");
        System.out.println("--------------------------------------------------------------------------------");

        for (Task task : tasks) {
            String status = task.isCompleted() ? "[ X ]" : "[   ]";
            System.out.printf("%-6d | %-10s | %-20s | %-35s\n",
                    task.getId(),
                    status,
                    truncate(task.getTitle(), 20),
                    truncate(task.getDescription(), 35));
        }
        System.out.println("--------------------------------------------------------------------------------");
    }

    public void displayMessage(String message) {
        System.out.println(message);
    }

    public void displayErrorMessage(String errorMessage) {
        System.err.println("[ERROR] " + errorMessage);
    }

    private String truncate(String text, int maxLength) {
        if (text == null) return "";
        if (text.length() <= maxLength) return text;
        return text.substring(0, maxLength - 3) + "...";
    }
}
