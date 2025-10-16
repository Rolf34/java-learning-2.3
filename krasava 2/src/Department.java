import java.util.List;

public class Department {
	private String departmentId;
	private String name;
	private String description;
	private Manager manager;
	private Department parentDepartment;
	private List<Employee> employees;
	private double budget;

	public Department(String departmentId, String name, String description, Manager manager,
					  Department parentDepartment, List<Employee> employees, double budget) {
		this.departmentId = departmentId;
		this.name = name;
		this.description = description;
		this.manager = manager;
		this.parentDepartment = parentDepartment;
		this.employees = employees;
		this.budget = budget;
	}


	public void addEmployee(Employee e) {}
	public void removeEmployee(Employee e) {}

	public String getDepartmentId() { return departmentId; }
	public String getName() { return name; }
	public String getDescription() { return description; }
	public Manager getManager() { return manager; }
	public Department getParentDepartment() { return parentDepartment; }
	public List<Employee> getEmployees() { return employees; }
	public double getBudget() { return budget; }

	@Override
	public String toString() {
		return "Department{" +
				"departmentId='" + departmentId + '\'' +
				", name='" + name + '\'' +
				", description='" + description + '\'' +
				", manager=" + (manager != null ? manager.getFirstName() + " " + manager.getLastName() : "null") +
				", parentDepartment=" + (parentDepartment != null ? parentDepartment.getName() : "null") +
				", employeesCount=" + (employees != null ? employees.size() : 0) +
				", budget=" + budget +
				'}';
	}
}
