import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class TaskService {

    // Store all tasks
    private ArrayList<Task> taskList;

    // Constructor
    public TaskService(ArrayList<Task> taskList) {
        this.taskList = taskList;
    }

    // ==========================
    // Add Task
    // ==========================
    public void addTask(Task task) {

        taskList.add(task);

        FileHandler.saveTasks(taskList);

        System.out.println("\nTask Added Successfully!");
    }

    // ==========================
    // View All Tasks
    // ==========================
    public void viewTasks() {

        if (taskList.isEmpty()) {

            System.out.println("\nNo Tasks Available.");
            return;
        }

        System.out.println("\n========== TASK LIST ==========");

        for (Task task : taskList) {

            System.out.println(task);
            System.out.println("--------------------------------");
        }
    }

    // ==========================
    // Update Task
    // ==========================
    public boolean updateTask(int taskId,
                              String title,
                              String description,
                              String dueDate,
                              TaskPriority priority,
                              TaskCategory category) {

        for (Task task : taskList) {

            if (task.getTaskId() == taskId) {

                task.setTitle(title);
                task.setDescription(description);
                task.setDueDate(dueDate);
                task.setPriority(priority);
                task.setCategory(category);

                FileHandler.saveTasks(taskList);

                return true;
            }
        }

        return false;
    }
    
    // ==========================
    // Delete Task
    // ==========================
    public boolean deleteTask(int taskId) {

        for (int i = 0; i < taskList.size(); i++) {

            if (taskList.get(i).getTaskId() == taskId) {

                taskList.remove(i);

                FileHandler.saveTasks(taskList);

                return true;
            }
        }

        return false;
    }

    // ==========================
    // Mark Task as Completed
    // ==========================
    public boolean markTaskCompleted(int taskId) {

        for (Task task : taskList) {

            if (task.getTaskId() == taskId) {

                task.setStatus(TaskStatus.COMPLETED);

                FileHandler.saveTasks(taskList);

                return true;
            }
        }

        return false;
    }

    // ==========================
    // Mark Task as Pending
    // ==========================
    public boolean markTaskPending(int taskId) {

        for (Task task : taskList) {

            if (task.getTaskId() == taskId) {

                task.setStatus(TaskStatus.PENDING);

                FileHandler.saveTasks(taskList);

                return true;
            }
        }

        return false;
    }

    // ==========================
    // Search Task By Title
    // ==========================
    public void searchTask(String title) {

        boolean found = false;

        for (Task task : taskList) {

            if (task.getTitle().equalsIgnoreCase(title)) {

                System.out.println(task);
                System.out.println("--------------------------------");

                found = true;
            }
        }

        if (!found) {

            System.out.println("Task Not Found.");
        }
    }

    // ==========================
    // Filter By Priority
    // ==========================
    public void filterByPriority(TaskPriority priority) {

        boolean found = false;

        for (Task task : taskList) {

            if (task.getPriority() == priority) {

                System.out.println(task);
                System.out.println("--------------------------------");

                found = true;
            }
        }

        if (!found) {
            System.out.println("No Task Found.");
        }
    }

    // ==========================
    // Filter By Category
    // ==========================
    public void filterByCategory(TaskCategory category) {

        boolean found = false;

        for (Task task : taskList) {

            if (task.getCategory() == category) {

                System.out.println(task);
                System.out.println("--------------------------------");

                found = true;
            }
        }

        if (!found) {
            System.out.println("No Task Found.");
        }
    }

    // ==========================
    // Filter By Status
    // ==========================
    public void filterByStatus(TaskStatus status) {

        boolean found = false;

        for (Task task : taskList) {

            if (task.getStatus() == status) {

                System.out.println(task);
                System.out.println("--------------------------------");

                found = true;
            }
        }

        if (!found) {
            System.out.println("No Task Found.");
        }
    }

    // ==========================
    // Sort By Task ID
    // ==========================
    public void sortByTaskId() {

        Collections.sort(taskList,
                Comparator.comparingInt(Task::getTaskId));

        viewTasks();
    }

    // ==========================
    // Sort By Title
    // ==========================
    public void sortByTitle() {

        Collections.sort(taskList,
                Comparator.comparing(Task::getTitle));

        viewTasks();
    }

    // ==========================
    // Sort By Due Date
    // ==========================
    public void sortByDueDate() {

        Collections.sort(taskList,
                Comparator.comparing(Task::getDueDate));

        viewTasks();
    }

    // ==========================
    // Identify Overdue Tasks
    // ==========================
    public void identifyOverdueTasks(String currentDate) {

        boolean found = false;

        for (Task task : taskList) {

            if (task.getDueDate().compareTo(currentDate) < 0
                    && task.getStatus() != TaskStatus.COMPLETED) {

                System.out.println(task);
                System.out.println("--------------------------------");

                found = true;
            }
        }

        if (!found) {
            System.out.println("No Overdue Tasks.");
        }
    }

    // ==========================
    // Task Summary
    // ==========================
    public void generateTaskSummary() {

        int total = taskList.size();
        int completed = 0;
        int pending = 0;
        int inProgress = 0;

        for (Task task : taskList) {

            if (task.getStatus() == TaskStatus.COMPLETED)
                completed++;

            else if (task.getStatus() == TaskStatus.PENDING)
                pending++;

            else if (task.getStatus() == TaskStatus.IN_PROGRESS)
                inProgress++;
        }

        System.out.println("\n========== TASK SUMMARY ==========");
        System.out.println("Total Tasks      : " + total);
        System.out.println("Completed Tasks  : " + completed);
        System.out.println("Pending Tasks    : " + pending);
        System.out.println("In Progress      : " + inProgress);
        System.out.println("==================================");
    }

    // ==========================
    // Get All Tasks
    // ==========================
    public ArrayList<Task> getTaskList() {
        return taskList;
    }

    // ==========================
    // Generate Next Task ID
    // ==========================
    public int getNextTaskId() {

        if (taskList.isEmpty()) {
            return 1;
        }

        int maxId = 0;

        for (Task task : taskList) {

            if (task.getTaskId() > maxId) {
                maxId = task.getTaskId();
            }
        }

        return maxId + 1;
    }
}