public class Position {
	private String positionId;
	private String title;
	private String description;
	private Department department;
	private Object salaryRange;
	private java.util.List<String> requiredSkills;
	private int accessLevel;

	public Position(String positionId, String title, String description, Department department,
					Object salaryRange, java.util.List<String> requiredSkills, int accessLevel) {
		this.positionId = positionId;
		this.title = title;
		this.description = description;
		this.department = department;
		this.salaryRange = salaryRange;
		this.requiredSkills = requiredSkills;
		this.accessLevel = accessLevel;
	}

	public String getPositionId() { return positionId; }
	public String getTitle() { return title; }

	@Override
	public String toString() {
		return "Position{" +
				"positionId='" + positionId + '\'' +
				", title='" + title + '\'' +
				'}';
	}
}
