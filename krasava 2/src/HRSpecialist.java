import java.util.List;

public class HRSpecialist {
	private String hrSpecialistId;
	private String firstName;
	private String lastName;
	private String email;
	private List<String> accessPermissions;
	private List<Department> managedDepartments;

	public HRSpecialist(String hrSpecialistId, String firstName, String lastName, String email,
						List<String> accessPermissions, List<Department> managedDepartments) {
		this.hrSpecialistId = hrSpecialistId;
		this.firstName = firstName;
		this.lastName = lastName;
		this.email = email;
		this.accessPermissions = accessPermissions;
		this.managedDepartments = managedDepartments;
	}

	@Override
	public String toString() {
		return "HRSpecialist{" +
				"hrSpecialistId='" + hrSpecialistId + '\'' +
				", firstName='" + firstName + '\'' +
				", lastName='" + lastName + '\'' +
				", email='" + email + '\'' +
				'}';
	}
}
