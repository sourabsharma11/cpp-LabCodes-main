class Employee {
    private int employeeId;
    private String name;
    private double basicSalary;

    public Employee(int employeeId, String name, double basicSalary) {
        this.employeeId = employeeId;
        this.name = name;
        this.basicSalary = basicSalary;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public String getName() {
        return name;
    }

    public double getBasicSalary() {
        return basicSalary;
    }

    public double calculateGrossSalary() {
        double hra = 0.20 * basicSalary;
        double da = 0.10 * basicSalary;
        double bonus = (basicSalary > 50000) ? (0.05 * basicSalary) : 0.0;
        return basicSalary + hra + da + bonus;
    }

    public void displaySalaryDetails() {
        System.out.println("ID: " + employeeId + " | Name: " + name + " | Basic: " + basicSalary + " | Gross: " + calculateGrossSalary());
    }

    public static Employee getHigherPaidEmployee(Employee e1, Employee e2) {
        return (e1.calculateGrossSalary() >= e2.calculateGrossSalary()) ? e1 : e2;
    }
}

public class EmployeeSalaryDemo {
    public static void main(String[] args) {
        Employee e1 = new Employee(101, "Rohan", 45000);
        Employee e2 = new Employee(102, "Sarah", 60000);
        Employee e3 = new Employee(103, "Lalu", 52000);

        e1.displaySalaryDetails();
        e2.displaySalaryDetails();
        e3.displaySalaryDetails();

        Employee higher = Employee.getHigherPaidEmployee(e1, e2);
        System.out.println("Higher paid between " + e1.getName() + " and " + e2.getName() + ": " + higher.getName());
    }
}
