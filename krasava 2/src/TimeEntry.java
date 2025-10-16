public class TimeEntry {
	private String timeEntryId;
	private Employee employee;
	private Project project;
	private Task task;
	private String startTime;
	private String endTime;
	private String duration;
	private String description;
	private String date;
	private boolean isApproved;

	public TimeEntry(String timeEntryId, Employee employee, Project project, Task task, String startTime,
					 String endTime, String duration, String description, String date, boolean isApproved) {
		this.timeEntryId = timeEntryId;
		this.employee = employee;
		this.project = project;
		this.task = task;
		this.startTime = startTime;
		this.endTime = endTime;
		this.duration = duration;
		this.description = description;
		this.date = date;
		this.isApproved = isApproved;
	}

	@Override
	public String toString() {
		return "TimeEntry{" +
				"timeEntryId='" + timeEntryId + '\'' +
				", employeeId=" + (employee != null ? employee.getEmployeeId() : "null") +
				'}';
	}
}
