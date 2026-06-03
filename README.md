# 📝 Enterprise To-Do CLI Application

Welcome to the **Enterprise To-Do CLI Application**, a clean, robust, object-oriented task management console application engineered in Java. Built using the industry-standard **Model-View-Controller (MVC)** architectural design pattern, this application demonstrates best practices in clean code, custom exception handling, and native Java binary persistence.

---

## 🧑‍💻 Developer Profile

* **Author:** Prashant Jain
* **Email:** [prashantjain.code@gmail.com](mailto:prashantjain.code@gmail.com)
* **Role:** Java Software Engineering Intern

---

## 🌟 Core Features

### 1. Robust Serialization & Persistence Engine
* **The Solution:** The system is equipped with automatic persistence using Java's Native Object Serialization. Tasks are persisted to a binary store file (`todo_store.ser`) under the `data/` directory.
* **Corrupt Data Safeguards:** The DAO bootstrap logic is designed defensively. If a serialization file is corrupted or missing, the system catches the violation gracefully, initializes a clean state, alerts the operator via error streams, and continues execution safely.

### 2. Zero-Buffer Input Parsing Engine
* **Input Integrity:** Standard Java command-line scanners often suffer from prompt-skipping bugs when mixing string and integer scanners. This application reads inputs strictly line-by-line using `scanner.nextLine().trim()`.
* **Dynamic Validation:** All numerical selections and IDs are parsed dynamically with active exception guards (`NumberFormatException`), preventing terminal application crashes due to unexpected keystrokes.

### 3. Model-View-Controller (MVC) Architecture
* **Decoupled Layers:**
  * **Model:** Handles raw data entities and in-memory list operations. Encapsulation is enforced by exposing list views via unmodifiable collections (`Collections.unmodifiableList`).
  * **View:** Manages presentation layouts, formats tabular CLI lists, and processes user prompts. Includes built-in text truncation to prevent console table overflows.
  * **Controller:** Acts as the traffic coordinator, routing requests, applying business logic rules, and handling exceptions.

### 4. Custom Error Handling Hierarchy
* Rather than generic runtimes, the app implements custom checked exceptions:
  * [TaskNotFoundException](file:///d:/CODING/Java%20Internship/src/Projects/ToDoList/exception/TaskNotFoundException.java): Triggered when trying to query or manipulate task records with a non-existent ID.
  * [DataPersistenceException](file:///d:/CODING/Java%20Internship/src/Projects/ToDoList/exception/DataPersistenceException.java): Triggered when file access permissions or system I/O streams fail during load or save events.

---

## 📂 Project Architecture & Directory Structure

The project directory is structured as follows:

```text
ToDoList/
│
├── Main.java                   # Main entry point bootstrapping MVC dependencies
├── README.md                   # Project documentation and developer profile
│
├── model/                      # Domain Entities and Data Access Objects (DAO)
│   ├── Task.java               # Represents a serializable Task entity
│   └── TaskRepository.java     # Manages in-memory state and binary serialization
│
├── view/                       # Presentation layer handling console user interface
│   └── ConsoleView.java        # Dynamic CLI rendering and string-safe scanner inputs
│
├── controller/                 # Workflow orchestration layer
│   └── TodoController.java     # Routes commands, handles business logic and inputs
│
├── exception/                  # Custom exceptions for domain-specific error handling
│   ├── TaskNotFoundException.java
│   └── DataPersistenceException.java
│
└── data/                       # Directory containing local serialized datastore
    └── todo_store.ser          # Compiled binary database state
```

---

## 🚀 Execution & Setup Guide

### Prerequisites
* **Java Development Kit (JDK):** Version 8 or higher.

### 1. Compilation
To compile the system, open your terminal at the root of the workspace directory (`Java Internship/src`) and run:

```bash
javac Projects/ToDoList/Main.java Projects/ToDoList/model/*.java Projects/ToDoList/view/*.java Projects/ToDoList/controller/*.java Projects/ToDoList/exception/*.java
```

Alternatively, you can compile from inside the `ToDoList` directory itself:

```bash
javac -d . Main.java model/*.java view/*.java controller/*.java exception/*.java
```

### 2. Running the Application
Once compiled successfully, run the application from the class root (`Java Internship/src`) using:

```bash
java Projects.ToDoList.Main
```

---

## 🛠️ Technological Stack

* **Core Language:** Java Standard Edition (SE)
* **Framework:** Vanilla Java (No external dependencies)
* **Storage Layer:** Java Object Serialization (Binary format)
* **Design Philosophy:** MVC Architecture, Encapsulation, SOLID principles, and Clean Exception Handling.
