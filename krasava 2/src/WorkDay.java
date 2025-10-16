public class WorkDay {
	private String workDayId;
	private Employee employee;
	private String date;
	private String startTime;
	private String endTime;
	private String breakDuration;
	private double totalWorkedHours;
	private boolean isCompleted;
	private String notes;

	public WorkDay(String workDayId, Employee employee, String date, String startTime, String endTime,
				   String breakDuration, double totalWorkedHours, boolean isCompleted, String notes) {
		this.workDayId = workDayId;
		this.employee = employee;
		this.date = date;
		this.startTime = startTime;
		this.endTime = endTime;
		this.breakDuration = breakDuration;
		this.totalWorkedHours = totalWorkedHours;
		this.isCompleted = isCompleted;
		this.notes = notes;
	}

	@Override
	public String toString() {
		return "WorkDay{" +
				"workDayId='" + workDayId + '\'' +
				", employeeId=" + (employee != null ? employee.getEmployeeId() : "null") +
				'}';
	}
}
