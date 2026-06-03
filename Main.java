package Projects.ToDoList;


import Projects.ToDoList.controller.TodoController;
import Projects.ToDoList.model.TaskRepository;
import Projects.ToDoList.view.ConsoleView;

/**
 * Execution initialization container providing cross-layer system bootstrap dependency injection.
 */
public class Main {
    public static void main(String[] args) {
        // Enforce centralized persistence location
        String storagePath = "D:/CODING/Java Internship/src/Projects/ToDoList/data/todo_store.ser";

        // Dependency Injection Setup
        TaskRepository repository = new TaskRepository(storagePath);
        ConsoleView view = new ConsoleView();
        TodoController controller = new TodoController(repository, view);

        // Start runtime loop
        controller.startApplicationLoop();
    }
}
