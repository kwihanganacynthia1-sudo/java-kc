package question2;

import static com.sun.tools.javac.jvm.ByteCodes.illegal;

public class Employee {
    private int employeeId;
    private String employeeName;
    private String employeeStatus;
    private double salary;
    public Employee(int employeeId, String employeeName, String employeeStatus, double salary){
        this.employeeId=employeeId;
        this.employeeName=employeeName;
        this.employeeStatus=employeeStatus;
        this.salary=salary;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public String getEmployeeName() {

        return employeeName;
    }

    public String getEmployeeStatus() {
        return employeeStatus;
    }

    public double getSalary() {
        return salary;
    }

    public void setEmployeeId(int employeeId) {

        this.employeeId = employeeId;
    }

    public void setEmployeeName(String employeeName) {

        this.employeeName = employeeName;
    }

    public void setEmployeeStatus(String employeeStatus) {

        this.employeeStatus = employeeStatus;
    }

    public void setSalary(double salary) {

        this.salary = salary;
    }
//    if (salary < 0){
//        System.out.println("Invalid salary! Salary cannot be negative. Setting to 0.");
//        this.salary = 0;
// else  {
//        this.salary=salary;
//        }

    public void displayinfo(){
        System.out.println("---------employee info-----------");
        System.out.println("ID     : " + employeeId);
        System.out.println("Name   : " + employeeName);
        System.out.println("Status : " + employeeStatus);
        System.out.println("Salary : $" + salary);
    }

    @Override
    public String toString() {
        return "Employee{" +
                "employeeId=" + employeeId +
                ", employeeName='" + employeeName + '\'' +
                ", employeeStatus='" + employeeStatus + '\'' +
                ", salary=" + salary +
                '}';
    }
}




