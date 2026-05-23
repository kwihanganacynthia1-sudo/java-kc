package question2;

public class Developer extends Employee {
    private int employeeId;
    private String employeeName;
    private String employeeStatus;
    private double salary;

    public Developer(int employeeId, String employeeName, String employeeStatus, double salary) {
        super(employeeId, employeeName, employeeStatus, salary);
        this.employeeId=employeeId;
        this.employeeName=employeeName;
        this.employeeStatus=employeeStatus;
        this.salary=salary;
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
    public double getSalary()


}

