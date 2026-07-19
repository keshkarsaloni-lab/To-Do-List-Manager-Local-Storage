import java.io.*;
import java.util.ArrayList;

public class FileHandler {

    private static final String FILE_NAME = "data/tasks.txt";

    // Save Tasks
    public static void saveTasks(ArrayList<Task> taskList) {

        File file = new File(FILE_NAME);

        if (file.getParentFile() != null) {
            file.getParentFile().mkdirs();
        }

        System.out.println("Saving File: " + file.getAbsolutePath());

        try (PrintWriter writer = new PrintWriter(new FileWriter(file))) {

            for (Task task : taskList) {

                writer.println(
                        task.getTaskId() + "," +
                        task.getTitle() + "," +
                        task.getDescription() + "," +
                        task.getDueDate() + "," +
                        task.getPriority() + "," +
                        task.getCategory() + "," +
                        task.getStatus() + "," +
                        task.getCreatedDate() + "," +
                        task.getCompletedDate()
                );
            }

            System.out.println("Tasks Saved Successfully.");

        } catch (IOException e) {

            System.out.println("Error Saving Tasks.");
            e.printStackTrace();
        }
    }

    // Load Tasks
    public static ArrayList<Task> loadTasks() {

        ArrayList<Task> taskList = new ArrayList<>();

        File file = new File(FILE_NAME);

        if (!file.exists()) {
            System.out.println("No existing task file found.");
            return taskList;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",");

                Task task = new Task(
                        Integer.parseInt(data[0]),
                        data[1],
                        data[2],
                        data[3],
                        TaskPriority.valueOf(data[4]),
                        TaskCategory.valueOf(data[5]),
                        TaskStatus.valueOf(data[6]),
                        data[7],
                        data.length > 8 ? data[8] : ""
                );

                taskList.add(task);
            }

        } catch (IOException e) {

            System.out.println("Error Loading Tasks.");
            e.printStackTrace();
        }

        return taskList;
    }
}