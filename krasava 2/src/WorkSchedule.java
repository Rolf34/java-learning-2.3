public class WorkSchedule {
	private String scheduleId;
	private String name;
	private int workingDaysPerWeek;
	private int hoursPerDay;
	private String startTime;
	private String endTime;
	private String breakDuration;
	private boolean isFlexible;

	public WorkSchedule(String scheduleId, String name, int workingDaysPerWeek, int hoursPerDay,
						String startTime, String endTime, String breakDuration, boolean isFlexible) {
		this.scheduleId = scheduleId;
		this.name = name;
		this.workingDaysPerWeek = workingDaysPerWeek;
		this.hoursPerDay = hoursPerDay;
		this.startTime = startTime;
		this.endTime = endTime;
		this.breakDuration = breakDuration;
		this.isFlexible = isFlexible;
	}

	public String getScheduleId() { return scheduleId; }
	public String getName() { return name; }

	@Override
	public String toString() {
		return "WorkSchedule{" +
				"scheduleId='" + scheduleId + '\'' +
				", name='" + name + '\'' +
				'}';
	}
}
