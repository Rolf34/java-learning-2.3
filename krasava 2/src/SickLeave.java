public class SickLeave {
	private String sickLeaveId;
	private Employee employee;
	private String startDate;
	private String endDate;
	private int days;
	private String medicalCertificateNumber;
	private String diagnosis;
	private boolean isDocumented;

	public SickLeave(String sickLeaveId, Employee employee, String startDate, String endDate, int days,
					 String medicalCertificateNumber, String diagnosis, boolean isDocumented) {
		this.sickLeaveId = sickLeaveId;
		this.employee = employee;
		this.startDate = startDate;
		this.endDate = endDate;
		this.days = days;
		this.medicalCertificateNumber = medicalCertificateNumber;
		this.diagnosis = diagnosis;
		this.isDocumented = isDocumented;
	}

	@Override
	public String toString() {
		return "SickLeave{" +
				"sickLeaveId='" + sickLeaveId + '\'' +
				", employeeId=" + (employee != null ? employee.getEmployeeId() : "null") +
				'}';
	}
}
