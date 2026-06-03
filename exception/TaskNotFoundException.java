package Projects.ToDoList.exception;

/**
 * Custom checked exception thrown when a requested task ID
 * cannot be located within the domain state.
 */
public class TaskNotFoundException extends Exception {
    private static final long serialVersionUID = 1L;

    public TaskNotFoundException(String message) {
        super(message);
    }
}