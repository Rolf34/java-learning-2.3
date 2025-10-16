public class Task {
	private String taskId;
	private String title;
	private String description;
	private Project project;
	private Employee assignedEmployee;
	private double estimatedHours;
	private double actualHours;
	private String priority;
	private String status;
	private String dueDate;

	public Task(String taskId, String title, String description, Project project, Employee assignedEmployee,
				double estimatedHours, double actualHours, String priority, String status, String dueDate) {
		this.taskId = taskId;
		this.title = title;
		this.description = description;
		this.project = project;
		this.assignedEmployee = assignedEmployee;
		this.estimatedHours = estimatedHours;
		this.actualHours = actualHours;
		this.priority = priority;
		this.status = status;
		this.dueDate = dueDate;
	}

	@Override
	public String toString() {
		return "Task{" +
				"taskId='" + taskId + '\'' +
				", title='" + title + '\'' +
				'}';
	}
}
