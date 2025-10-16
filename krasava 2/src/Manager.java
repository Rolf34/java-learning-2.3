import java.util.List;

public class Manager {
	private String managerId;
	private String firstName;
	private String lastName;
	private String email;
	private Department department;
	private List<Employee> subordinates;
	private int accessLevel;
	private boolean canApproveVacations;

	public Manager(String managerId, String firstName, String lastName, String email,
				   Department department, List<Employee> subordinates, int accessLevel, boolean canApproveVacations) {
		this.managerId = managerId;
		this.firstName = firstName;
		this.lastName = lastName;
		this.email = email;
		this.department = department;
		this.subordinates = subordinates;
		this.accessLevel = accessLevel;
		this.canApproveVacations = canApproveVacations;
	}

	// stub methods
	public void approveVacation() {}
	public void rejectVacation() {}

	public String getManagerId() { return managerId; }
	public String getFirstName() { return firstName; }
	public String getLastName() { return lastName; }
	public String getEmail() { return email; }
	public Department getDepartment() { return department; }
	public List<Employee> getSubordinates() { return subordinates; }

	@Override
	public String toString() {
		return "Manager{" +
				"managerId='" + managerId + '\'' +
				", firstName='" + firstName + '\'' +
				", lastName='" + lastName + '\'' +
				", email='" + email + '\'' +
				", department=" + (department != null ? department.getName() : "null") +
				", subordinatesCount=" + (subordinates != null ? subordinates.size() : 0) +
				'}';
	}
}
