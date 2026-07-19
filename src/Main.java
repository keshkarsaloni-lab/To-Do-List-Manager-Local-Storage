import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Task> taskList = FileHandler.loadTasks();

        TaskService taskService = new TaskService(taskList);

        while (true) {

            System.out.println("\n=================================");
            System.out.println("        TO-DO LIST MANAGER");
            System.out.println("=================================");

            System.out.println("1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Update Task");
            System.out.println("4. Delete Task");
            System.out.println("5. Mark Task as Completed");
            System.out.println("6. Mark Task as Pending");
            System.out.println("7. Search Task");
            System.out.println("8. Filter By Priority");
            System.out.println("9. Filter By Category");
            System.out.println("10. Filter By Status");
            System.out.println("11. Sort By Task ID");
            System.out.println("12. Sort By Title");
            System.out.println("13. Sort By Due Date");
            System.out.println("14. Overdue Tasks");
            System.out.println("15. Task Summary");
            System.out.println("16. Exit");

            System.out.print("\nEnter Your Choice : ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:

                    System.out.print("Enter Title: ");
                    String title = sc.nextLine();

                    System.out.print("Enter Description: ");
                    String description = sc.nextLine();

                    System.out.print("Enter Due Date (yyyy-MM-dd): ");
                    String dueDate = sc.nextLine();

                    System.out.print("Enter Priority (LOW/MEDIUM/HIGH/CRITICAL): ");
                    TaskPriority priority =
                            TaskPriority.valueOf(sc.nextLine().toUpperCase());

                    System.out.print("Enter Category (PERSONAL/STUDY/WORK/HEALTH/SHOPPING/OTHER): ");
                    TaskCategory category =
                            TaskCategory.valueOf(sc.nextLine().toUpperCase());

                    Task task = new Task(
                            taskService.getNextTaskId(),
                            title,
                            description,
                            dueDate,
                            priority,
                            category,
                            TaskStatus.PENDING,
                            LocalDate.now().toString(),
                            ""
                    );

                    taskService.addTask(task);

                    break;

                case 2:

                    taskService.viewTasks();

                    break;

                case 3:

                    System.out.print("Enter Task ID: ");
                    int updateId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("New Title: ");
                    String newTitle = sc.nextLine();

                    System.out.print("New Description: ");
                    String newDescription = sc.nextLine();

                    System.out.print("New Due Date (yyyy-MM-dd): ");
                    String newDueDate = sc.nextLine();

                    System.out.print("New Priority (LOW/MEDIUM/HIGH/CRITICAL): ");
                    TaskPriority newPriority =
                            TaskPriority.valueOf(sc.nextLine().toUpperCase());

                    System.out.print("New Category (PERSONAL/STUDY/WORK/HEALTH/SHOPPING/OTHER): ");
                    TaskCategory newCategory =
                            TaskCategory.valueOf(sc.nextLine().toUpperCase());

                    if (taskService.updateTask(
                            updateId,
                            newTitle,
                            newDescription,
                            newDueDate,
                            newPriority,
                            newCategory)) {

                        System.out.println("Task Updated Successfully.");

                    } else {

                        System.out.println("Task Not Found.");
                    }

                    break;

                case 4:

                    System.out.print("Enter Task ID: ");
                    int deleteId = sc.nextInt();

                    if (taskService.deleteTask(deleteId)) {

                        System.out.println("Task Deleted Successfully.");

                    } else {

                        System.out.println("Task Not Found.");
                    }

                    break;
                
                case 5:

                    System.out.print("Enter Task ID: ");
                    int completedId = sc.nextInt();

                    if (taskService.markTaskCompleted(completedId)) {

                        System.out.println("Task Marked as Completed.");

                    } else {

                        System.out.println("Task Not Found.");
                    }

                    break;

                case 6:

                    System.out.print("Enter Task ID: ");
                    int pendingId = sc.nextInt();

                    if (taskService.markTaskPending(pendingId)) {

                        System.out.println("Task Marked as Pending.");

                    } else {

                        System.out.println("Task Not Found.");
                    }

                    break;

                case 7:

                    sc.nextLine();

                    System.out.print("Enter Task Title: ");
                    String searchTitle = sc.nextLine();

                    taskService.searchTask(searchTitle);

                    break;

                case 8:

                    sc.nextLine();

                    System.out.print("Enter Priority (LOW/MEDIUM/HIGH/CRITICAL): ");

                    TaskPriority priorityFilter =
                            TaskPriority.valueOf(sc.nextLine().toUpperCase());

                    taskService.filterByPriority(priorityFilter);

                    break;

                case 9:

                    sc.nextLine();

                    System.out.print("Enter Category (PERSONAL/STUDY/WORK/HEALTH/SHOPPING/OTHER): ");

                    TaskCategory categoryFilter =
                            TaskCategory.valueOf(sc.nextLine().toUpperCase());

                    taskService.filterByCategory(categoryFilter);

                    break;

                case 10:

                    sc.nextLine();

                    System.out.print("Enter Status (PENDING/IN_PROGRESS/COMPLETED): ");

                    TaskStatus status =
                            TaskStatus.valueOf(sc.nextLine().toUpperCase());

                    taskService.filterByStatus(status);

                    break;

                case 11:

                    taskService.sortByTaskId();

                    break;

                case 12:

                    taskService.sortByTitle();

                    break;

                case 13:

                    taskService.sortByDueDate();

                    break;

                case 14:

                    sc.nextLine();

                    System.out.print("Enter Current Date (yyyy-MM-dd): ");

                    String currentDate = sc.nextLine();

                    taskService.identifyOverdueTasks(currentDate);

                    break;

                case 15:

                    taskService.generateTaskSummary();

                    break;

                case 16:

                    System.out.println("\nThank You for using To-Do List Manager.");

                    sc.close();

                    System.exit(0);

                    break;

                default:

                    System.out.println("\nInvalid Choice! Please Try Again.");
            }
        }
    }
}