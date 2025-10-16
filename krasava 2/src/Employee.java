// ...existing code...

public class Employee {
    private String employeeId;
    private String firstName;
    private String lastName;
    private String email;
    private String phoneNumber;
    private Department department;
    private Position position;
    private String hireDate; // keep simple string for practicum
    private double salary;
    private WorkSchedule workSchedule;
    private boolean isActive;

    public Employee(String employeeId, String firstName, String lastName, String email, String phoneNumber,
                    Department department, Position position, String hireDate, double salary,
                    WorkSchedule workSchedule, boolean isActive) {
        this.employeeId = employeeId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.department = department;
        this.position = position;
        this.hireDate = hireDate;
        this.salary = salary;
        this.workSchedule = workSchedule;
        this.isActive = isActive;
    }

    // Methods with empty implementation as required by the task
    public void startWorkDay() {}
    public void endWorkDay() {}
    public void requestVacation() {}
    public void requestSickLeave() {}

    @Override
    public String toString() {
        return "Employee{" +
                "employeeId='" + employeeId + '\'' +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", email='" + email + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", department=" + (department != null ? department.getName() : "null") +
                ", position=" + (position != null ? position.getTitle() : "null") +
                ", hireDate='" + hireDate + '\'' +
                ", salary=" + salary +
                ", workSchedule=" + (workSchedule != null ? workSchedule.getName() : "null") +
                ", isActive=" + isActive +
                '}';
    }

    public String getEmployeeId() { return employeeId; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getEmail() { return email; }
    public String getPhoneNumber() { return phoneNumber; }
    public Department getDepartment() { return department; }
    public Position getPosition() { return position; }
    public String getHireDate() { return hireDate; }
    public double getSalary() { return salary; }
    public WorkSchedule getWorkSchedule() { return workSchedule; }
    public boolean isActive() { return isActive; }

}
