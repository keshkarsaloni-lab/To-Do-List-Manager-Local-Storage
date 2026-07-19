### 📋 To-Do List Manager

---

# 📖 Overview

The **To-Do List Manager** is a Java console-based application that helps users create, organize, update, and track daily tasks. It is developed using Core Java, Object-Oriented Programming (OOP), Collections Framework, and File Handling.

---

# ❓ Problem Statement

Managing daily tasks manually can lead to missed deadlines and poor organization. This project provides a simple Java-based solution to create, organize, update, and track tasks efficiently.

---

# 🌍 Industry Relevance

Task management systems are widely used in software development, project management, education, and business organizations to organize tasks, track progress, and improve productivity. This project demonstrates the core concepts used in real-world task management applications.

---

# ☕ Java Concepts Used

This project demonstrates the practical use of:

- Core Java
- Object-Oriented Programming (OOP)
- Classes & Objects
- ArrayList
- Enums
- File Handling
- Exception Handling
- Collections Framework
- LocalDate API

---

# ✨ Features

- Add, update, and delete tasks
- Mark tasks as completed or pending
- Search tasks by title
- Filter tasks by priority, category, and status
- Sort tasks by ID, title, and due date
- Identify overdue tasks
- Generate task summary
- Menu-driven console interface

---

# 🔄 Task Lifecycle

The application follows a structured lifecycle for managing every task from creation to completion.

```text
                Create Task
                     │
                     ▼
             Assign Priority
                     │
                     ▼
             Assign Category
                     │
                     ▼
              Save Task
                     │
                     ▼
              View Task List
                     │
         ┌───────────┼───────────┐
         ▼           ▼           ▼
     Update      Search      Filter
         │           │           │
         └───────────┼───────────┘
                     ▼
              Sort Tasks
                     │
                     ▼
         Mark Completed / Pending
                     │
                     ▼
          Check Overdue Tasks
                     │
                     ▼
         Generate Task Summary
                     │
                     ▼
              Delete Task (Optional)
```

The lifecycle ensures that users can easily create, monitor, update, and complete tasks while maintaining an organized workflow.

---

# 🏗️ System Architecture

The project follows a modular architecture where each class is responsible for a specific functionality.

```text
                     User
                       │
                       ▼
                 Main.java
                       │
                       ▼
              Menu Driven System
                       │
                       ▼
               TaskService.java
        ┌──────────────┼──────────────┐
        ▼              ▼              ▼
   Task.java     FileHandler.java     Reports
        │
        ▼
 ┌───────────────┐
 │ TaskPriority  │
 │ TaskCategory  │
 │ TaskStatus    │
 └───────────────┘
```

### Architecture Description

**Main.java** – Entry point of the application and manages the menu.

**TaskService.java** – Handles all task management operations.

**Task.java** – Represents the task object and its details.

**FileHandler.java** – Manages file handling operations.

**Enums** – Define task priority, category, and status.

---

# 📂 Folder Structure

```text
To-Do-List-Manager/
│
├── .vscode/
├── data/
├── docs/
├── logs/
├── outputs/
├── screenshots/
│
├── src/
│   ├── Main.java
│   ├── Task.java
│   ├── TaskService.java
│   ├── FileHandler.java
│   ├── TaskPriority.java
│   ├── TaskCategory.java
│   └── TaskStatus.java
│
├── README.md
└── .gitignore
```

---

# 💾 Local Storage Approach

The project is designed to use Java File Handling for storing task data in a local text file (`tasks.txt`). This demonstrates the implementation of basic file handling concepts in Java.

---

### Storage Workflow

```text
User Input
     │
     ▼
Task Object Created
     │
     ▼
Stored in ArrayList
     │
     ▼
FileHandler.java
     │
     ▼
tasks.txt
```

This lightweight storage mechanism makes the application simple, portable, and suitable for learning Java File Handling concepts.

---

# ▶️ How to Run

## Prerequisites

Before running the project, ensure the following software is installed:

- Java JDK 8 or above
- VS Code / IntelliJ IDEA / Eclipse
- Command Prompt or Terminal

---

## Run Using Command Prompt

### Step 1: Open Terminal

Navigate to the project source folder.

```bash
cd src
```

### Step 2: Compile the Project

```bash
javac *.java
```

### Step 3: Execute the Application

```bash
java Main
```

The To-Do List Manager application will start, and the main menu will be displayed.

---

## Run Using VS Code

1. Open the project folder in VS Code.
2. Install the Java Extension Pack (if not already installed).
3. Open `Main.java`.
4. Click the **Run** button or press **Ctrl + F5**.
5. The console application will start.

---

## Run Using IntelliJ IDEA

1. Create or open a Java Project.
2. Copy all source files into the `src` directory.
3. Configure the JDK.
4. Right-click on `Main.java`.
5. Select **Run Main**.

---

## 🖥️ Sample Menu

```text
=========================================
        TO-DO LIST MANAGER
=========================================

1. Add Task
2. View All Tasks
3. Update Task
4. Delete Task
5. Mark Task Completed
6. Mark Task Pending
7. Search Task
8. Filter by Priority
9. Filter by Category
10. Filter by Status
11. Sort by Task ID
12. Sort by Task Title
13. Sort by Due Date
14. Identify Overdue Tasks
15. Generate Task Summary
16. Exit

Enter your choice:
```

---

## 💻 Sample Output

### Example 1: Add Task

```text
Enter Task Title:
Complete Java Assignment

Enter Description:
Finish File Handling Module

Enter Due Date (YYYY-MM-DD):
2026-07-25

Select Priority:
HIGH

Select Category:
STUDY

Task Added Successfully!
```

---

### Example 2: View Tasks

```text
----------------------------------------
Task ID      : 1

Title        : Complete Java Assignment

Description  : Finish File Handling Module

Priority     : HIGH

Category     : STUDY

Status       : PENDING

Due Date     : 2026-07-25

Created Date : 2026-07-19

Completed    : Not Completed
----------------------------------------
```

---

### Example 3: Task Summary

```text
========== TASK SUMMARY ==========

Total Tasks      : 8

Completed Tasks  : 5

Pending Tasks    : 3

Overdue Tasks    : 1

==================================
```

---

## 📸 Screenshots

![Home Menu](screenshots/01_home_menu.png)

![Add Task](screenshots/02_add_task.png)

![View Tasks](screenshots/03_view_tasks.png)

![Update Task](screenshots/04_update_task.png)

![Delete Task](screenshots/05_delete_task.png)

![Mark Completed](screenshots/06_mark_completed.png)

![Mark Pending](screenshots/07_mark_pending.png)

![Search Task](screenshots/08_search_task.png)

![Filter by Priority](screenshots/09_filter_priority.png)

![Filter by Category](screenshots/10_filter_category.png)

![Filter by Status](screenshots/11_filter_status.png)

![Sort by ID](screenshots/12_sort_by_id.png)

![Sort by Title](screenshots/13_sort_by_title.png)

![Sort by Due Date](screenshots/14_sort_by_due_date.png)

![Task Summary](screenshots/15_task_summary.png)

![Exit](screenshots/16_exit.png)

---

# ⚠️ Limitations

The current version has a few limitations:

- Console-based interface
- Single-user application
- Local text file storage
- No authentication system
- No reminder or notification feature

---

# 🚀 Future Improvements

The project can be enhanced by adding:

- JavaFX or Swing GUI
- MySQL Database Integration
- User Authentication
- Task Reminders and Notifications
- Cloud Storage Support
- Multi-user Functionality

---

# 📚 Learning Outcomes

This project helped strengthen practical knowledge of:

- Core Java Programming
- Object-Oriented Programming (OOP)
- Collections Framework
- File Handling
- Exception Handling
- Modular Programming
- Problem Solving
- Console Application Development

---

# ✅ Conclusion

The **To-Do List Manager** is a Java Console-Based Task Management System that demonstrates the practical implementation of Core Java, Object-Oriented Programming, Collections Framework, and File Handling. The application provides essential task management features such as task creation, updating, searching, filtering, sorting, and status tracking through a simple menu-driven interface.

This project serves as a strong learning resource for Java programming and is suitable for academic submissions, GitHub portfolios, internship applications, and interview preparation.

---

# 👩‍💻 Author

Saloni Keshkar

---