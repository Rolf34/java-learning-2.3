import java.util.List;

public class Project {
	private String projectId;
	private String name;
	private String description;
	private String startDate;
	private String endDate;
	private Manager projectManager;
	private List<Employee> participants;
	private double estimatedHours;
	private double actualHours;
	private String status;

	public Project(String projectId, String name, String description, String startDate, String endDate,
				   Manager projectManager, List<Employee> participants, double estimatedHours, double actualHours, String status) {
		this.projectId = projectId;
		this.name = name;
		this.description = description;
		this.startDate = startDate;
		this.endDate = endDate;
		this.projectManager = projectManager;
		this.participants = participants;
		this.estimatedHours = estimatedHours;
		this.actualHours = actualHours;
		this.status = status;
	}

	@Override
	public String toString() {
		return "Project{" +
				"projectId='" + projectId + '\'' +
				", name='" + name + '\'' +
				'}';
	}
}
