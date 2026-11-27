# Project Manager

A Java Swing desktop application for managing employees and work tasks. The application supports simple time-based tasks, composite tasks made from existing tasks, employee assignment, status updates, and work-duration calculation.

## Features

- Hire employees with a unique ID and name.
- Add simple tasks with a start and end hour.
- Combine unassigned simple tasks into a complex task.
- Assign simple or complex tasks to employees.
- Mark assigned tasks as completed or uncompleted.
- Calculate an employee's completed work duration.
- Persist employees and tasks in `data.ser`.

## Technology

- Java 17
- Java Swing
- Maven
- Java serialization

## Project Structure

```text
src/main/java/
├── controller/       Application event handling
├── management/       Employee and task management, persistence
├── model/            Employee, simple task, and complex task models
├── view/             Swing user-interface windows
└── org/example/Main.java
```

## Requirements

- JDK 17 or newer
- Maven 3.6 or newer

## Run the Application

From the project root:

```powershell
mvn clean compile
java -cp target/classes org.example.Main
```

On first startup, the application creates a new in-memory task manager if `data.ser` cannot be loaded. Employee and task changes are saved to `data.ser` after each successful operation.

## Usage

1. Select **Hire employee** and enter an employee ID and name.
2. Select **Add simple task** and enter a task ID, start hour, and end hour.
3. Open **View employees**, select an employee, and assign an available task.
4. Use **Modify status** to switch a task between `Completed` and `Uncompleted`.
5. Use **Calculate work duration** to sum the duration of completed tasks assigned to the employee.

To create a complex task, select **Add complex task**, choose one or more unassigned tasks, and submit the selection. The complex task's duration is the sum of its component tasks' durations.
