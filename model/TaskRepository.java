package Projects.ToDoList.model;

import Projects.ToDoList.exception.DataPersistenceException;
import Projects.ToDoList.exception.TaskNotFoundException;

import java.io.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * DAO component coordinating in-memory dynamic state storage and native binary disk persistence.
 */
public class TaskRepository {
    private List<Task> tasks;
    private final String storageFilePath;
    private int nextId;

    public TaskRepository(String storageFilePath) {
        this.tasks = new ArrayList<>();
        this.storageFilePath = storageFilePath;

        File file = new File(storageFilePath);
        if (file.exists()) {
            try {
                this.loadTasks();
            } catch (DataPersistenceException e) {
                System.err.println("Warning: Core data file corrupted. Initializing clean repository state. Cause: " + e.getMessage());
                this.nextId = 1;
            }
        } else {
            this.nextId = 1;
        }
    }

    public void saveTasks() throws DataPersistenceException {
        File file = new File(storageFilePath);
        File parentDir = file.getParentFile();
        if (parentDir != null && !parentDir.exists()) {
            parentDir.mkdirs();
        }

        try (FileOutputStream fos = new FileOutputStream(file);
             ObjectOutputStream oos = new ObjectOutputStream(fos)) {

            oos.writeObject(this.tasks);
            oos.writeInt(this.nextId);
            oos.flush();

        } catch (IOException e) {
            throw new DataPersistenceException("Failed to safely serialize task data to path: " + this.storageFilePath, e);
        }
    }

    @SuppressWarnings("unchecked")
    public void loadTasks() throws DataPersistenceException {
        File file = new File(this.storageFilePath);
        if (!file.exists() || file.length() == 0) {
            this.tasks = new ArrayList<>();
            this.nextId = 1;
            return;
        }

        try (FileInputStream fis = new FileInputStream(file);
             ObjectInputStream ois = new ObjectInputStream(fis)) {

            this.tasks = (List<Task>) ois.readObject();
            this.nextId = ois.readInt();

        } catch (IOException | ClassNotFoundException e) {
            throw new DataPersistenceException("Failed to safely deserialize task data from path: " + this.storageFilePath, e);
        }
    }

    public Task addTask(String title, String description) throws DataPersistenceException {
        Task newTask = new Task(this.nextId, title, description);
        this.tasks.add(newTask);
        this.nextId++;
        this.saveTasks();
        return newTask;
    }

    public List<Task> getAllTasks() {
        return Collections.unmodifiableList(this.tasks);
    }

    public Task findById(int id) throws TaskNotFoundException {
        for (Task task : tasks) {
            if (task.getId() == id) {
                return task;
            }
        }
        throw new TaskNotFoundException("Operation Failed: Task with ID " + id + " does not exist.");
    }

    public void deleteTask(int id) throws TaskNotFoundException, DataPersistenceException {
        Task targetTask = findById(id);
        this.tasks.remove(targetTask);
        this.saveTasks();
    }
}