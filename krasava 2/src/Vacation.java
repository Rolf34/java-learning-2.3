public class Vacation {
	private String vacationId;
	private Employee employee;
	private String startDate;
	private String endDate;
	private int days;
	private String type;
	private String status;
	private Manager approvedBy;
	private String requestDate;
	private String reason;

	public Vacation(String vacationId, Employee employee, String startDate, String endDate, int days,
					String type, String status, Manager approvedBy, String requestDate, String reason) {
		this.vacationId = vacationId;
		this.employee = employee;
		this.startDate = startDate;
		this.endDate = endDate;
		this.days = days;
		this.type = type;
		this.status = status;
		this.approvedBy = approvedBy;
		this.requestDate = requestDate;
		this.reason = reason;
	}

	@Override
	public String toString() {
		return "Vacation{" +
				"vacationId='" + vacationId + '\'' +
				", employeeId=" + (employee != null ? employee.getEmployeeId() : "null") +
				'}';
	}
}
