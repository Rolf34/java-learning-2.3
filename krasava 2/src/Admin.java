public class Admin {
	private String adminId;
	private String username;
	private String email;
	private boolean fullAccess;
	private String lastLoginDate;

	public Admin(String adminId, String username, String email, boolean fullAccess, String lastLoginDate) {
		this.adminId = adminId;
		this.username = username;
		this.email = email;
		this.fullAccess = fullAccess;
		this.lastLoginDate = lastLoginDate;
	}

	@Override
	public String toString() {
		return "Admin{" +
				"adminId='" + adminId + '\'' +
				", username='" + username + '\'' +
				", email='" + email + '\'' +
				", fullAccess=" + fullAccess +
				'}';
	}
}
