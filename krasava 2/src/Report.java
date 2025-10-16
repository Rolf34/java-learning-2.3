public class Report {
	private String reportId;
	private String title;
	private String type;
	private String generatedBy;
	private String generationDate;
	private String periodStart;
	private String periodEnd;
	private Object data;
	private String format;

	public Report(String reportId, String title, String type, String generatedBy, String generationDate,
				  String periodStart, String periodEnd, Object data, String format) {
		this.reportId = reportId;
		this.title = title;
		this.type = type;
		this.generatedBy = generatedBy;
		this.generationDate = generationDate;
		this.periodStart = periodStart;
		this.periodEnd = periodEnd;
		this.data = data;
		this.format = format;
	}

	@Override
	public String toString() {
		return "Report{" +
				"reportId='" + reportId + '\'' +
				", title='" + title + '\'' +
				'}';
	}
}
