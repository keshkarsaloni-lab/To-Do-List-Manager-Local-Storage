public class Task {

    // =========================
    // Data Members
    // =========================

    private int taskId;
    private String title;
    private String description;
    private String dueDate;
    private TaskPriority priority;
    private TaskCategory category;
    private TaskStatus status;
    private String createdDate;     // Task creation date
    private String completedDate;   // Completion date (optional)

    // =========================
    // Default Constructor
    // =========================

    public Task() {
    }

    // =========================
    // Parameterized Constructor
    // =========================

    public Task(int taskId,
                String title,
                String description,
                String dueDate,
                TaskPriority priority,
                TaskCategory category,
                TaskStatus status,
                String createdDate,
                String completedDate) {

        this.taskId = taskId;
        this.title = title;
        this.description = description;
        this.dueDate = dueDate;
        this.priority = priority;
        this.category = category;
        this.status = status;
        this.createdDate = createdDate;
        this.completedDate = completedDate;
    }

    // =========================
    // Getters
    // =========================

    public int getTaskId() {
        return taskId;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getDueDate() {
        return dueDate;
    }

    public TaskPriority getPriority() {
        return priority;
    }

    public TaskCategory getCategory() {
        return category;
    }

    public TaskStatus getStatus() {
        return status;
    }

    public String getCreatedDate() {
        return createdDate;
    }

    public String getCompletedDate() {
        return completedDate;
    }

    // =========================
    // Setters
    // =========================

    public void setTaskId(int taskId) {
        this.taskId = taskId;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setDueDate(String dueDate) {
        this.dueDate = dueDate;
    }

    public void setPriority(TaskPriority priority) {
        this.priority = priority;
    }

    public void setCategory(TaskCategory category) {
        this.category = category;
    }

    public void setStatus(TaskStatus status) {
        this.status = status;
    }

    public void setCreatedDate(String createdDate) {
        this.createdDate = createdDate;
    }

    public void setCompletedDate(String completedDate) {
        this.completedDate = completedDate;
    }

    // =========================
    // Display Task
    // =========================

    @Override
    public String toString() {

        return "\n========== TASK DETAILS ==========" +
               "\nTask ID        : " + taskId +
               "\nTitle          : " + title +
               "\nDescription    : " + description +
               "\nPriority       : " + priority +
               "\nCategory       : " + category +
               "\nStatus         : " + status +
               "\nDue Date       : " + dueDate +
               "\nCreated Date   : " + createdDate +
               "\nCompleted Date : " +
               (completedDate == null || completedDate.isEmpty()
                       ? "Not Completed"
                       : completedDate) +
               "\n==================================";
    }
}