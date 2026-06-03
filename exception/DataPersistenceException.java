package Projects.ToDoList.exception;

public class DataPersistenceException extends Exception {
    private static final long serialVersionUID = 1L;

    public DataPersistenceException(String message, Throwable cause) {
        super(message, cause);
    }
}
