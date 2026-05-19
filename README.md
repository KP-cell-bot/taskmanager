# Task Manager Application

A desktop task management application built in Java with JavaFX, developed as part of the **CIS096-1 – Principles of Programming and Data Structures** module at the University of Bedfordshire.

## Author

**Konrad Popielarczyk** — Student ID: 2514260

---

## Description

The Task Manager allows a single user to create, edit, delete, and filter tasks. Each task has a title, description, priority, status, deadline, and optional tags. All data is automatically saved to a local JSON file and restored on next launch.

---

## Features

- ✅ Add, edit, and delete tasks
- 🔍 Filter by status (To Do / In Progress / Completed), High Priority, or Overdue
- 🟢 Colour-coded rows — green for completed, red for overdue
- 📊 Statistics window — completion rate, average age, overdue count, status breakdown
- 💾 Automatic JSON persistence (`tasks.json`)
- 🧪 Unit tests with JUnit 5

---

## Tech Stack

| Technology | Version |
|------------|---------|
| Java       | 21      |
| JavaFX     | 21.0.2  |
| Maven      | 3.x     |
| org.json   | 20231013|
| JUnit 5    | 5.10.0  |

---

## Project Structure

```
taskmanager/
├── pom.xml
└── src/
    ├── main/java/taskmanager/
    │   ├── AppLauncher.java          # Entry point (run this)
    │   ├── Main.java                 # JavaFX Application
    │   ├── controller/
    │   │   ├── MainController.java
    │   │   ├── TaskWindowController.java
    │   │   └── StatsWindowController.java
    │   ├── model/
    │   │   ├── Task.java
    │   │   ├── TaskManager.java
    │   │   ├── Priority.java
    │   │   ├── Status.java
    │   │   └── Tag.java
    │   └── util/
    │       ├── StatsCalculator.java
    │       └── TaskFilter.java
    ├── main/resources/taskmanager/
    │   ├── style.css
    │   └── view/
    │       ├── MainWindow.fxml
    │       ├── TaskWindow.fxml
    │       └── StatsWindow.fxml
    └── test/java/taskmanager/
        ├── TaskManagerTest.java
        └── StatsCalculatorTest.java
```

---

## How to Run

### Requirements
- JDK 21 or higher
- Maven (or use IntelliJ IDEA with Maven support)

### In IntelliJ IDEA
1. Open the project (`File → Open → select the taskmanager folder`)
2. Wait for Maven to download dependencies
3. Run **`AppLauncher.java`** (not `Main.java`)

> ⚠️ **Important:** Always run `AppLauncher`, not `Main`. Running `Main` directly causes a *"JavaFX runtime components are missing"* error in IntelliJ.

### Via Maven (command line)
```bash
mvn javafx:run
```

---

## OOP Principles Demonstrated

| Principle     | Where applied |
|---------------|---------------|
| Encapsulation | All fields in `Task` are private; accessed via getters/setters |
| Abstraction   | `TaskManager` hides JSON persistence behind a simple API |
| Inheritance   | `Main` extends `javafx.application.Application` |
| Polymorphism  | `Priority` and `Status` enums used polymorphically in filters and statistics |

---

## Module Info

- **Unit:** CIS096-1 – Principles of Programming and Data Structures
- **Assessment:** Assessment 2 – Individual Project
- **Submission:** 19/05/2026
- **Supervisor:** Dr. Muhammad Habib ur Rehman
