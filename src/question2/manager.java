package question2;

public class manager extends Employee {
    private int employeeId;
    private String employeeName;
    private String employeeStatus;
    private double salary;

    public manager(int employeeId, String employeeName, String employeeStatus, double salary) {
        super(employeeId, employeeName, employeeStatus, salary);

    }

    @Override
    public int getEmployeeId() {
        return employeeId;
    }

    @Override
    public String getEmployeeName() {
        return employeeName;
    }

    @Override
    public String getEmployeeStatus() {
        return employeeStatus;
    }

    @Override
    public double getSalary() {
        return salary;
    }

    @Override
    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    @Override
    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    @Override
    public void setEmployeeStatus(String employeeStatus) {
        this.employeeStatus = employeeStatus;
    }

    @Override
    public void setSalary(double salary) {
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "manager{" +
                "employeeId=" + employeeId +
                ", employeeName='" + employeeName + '\'' +
                ", employeeStatus='" + employeeStatus + '\'' +
                ", salary=" + salary +
                '}';
    }
}
