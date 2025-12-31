package salary;

public class app {
    public static void main(String[] args) {

        Employee[] employees = {
            new Employee(101, "Bharath", 60000, "Software Engineer"),
            new Employee(102, "Ravi", 45000, "Tester"),
            new Employee(103, "Anil", 75000, "Manager"),
            new Employee(104, "Sita", 52000, "Developer")
        };

        System.out.println("Employees with salary greater than 50,000:");
        for (Employee e : employees) {
            if (e.salary > 50000) {
                e.display();
            }
        }

        double totalSalary = 0;
        for (Employee e : employees) {
            totalSalary += e.salary;
        }

        double averageSalary = totalSalary / employees.length;
        System.out.println("\nAverage Salary: " + averageSalary);
    }
}
