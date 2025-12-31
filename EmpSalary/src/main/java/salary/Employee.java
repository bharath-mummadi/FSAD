package salary;

public class Employee {
    int empId;
    String empName;
    double salary;
    String designation;

    Employee(int empId, String empName, double salary, String designation) {
        this.empId = empId;
        this.empName = empName;
        this.salary = salary;
        this.designation = designation;
    }

    void display() {
        System.out.println(empId + " " + empName + " " + salary + " " + designation);
    }
}
