abstract class Employee {
    String name;
    int employeeId;

    Employee(String name, int employeeId) {
        this.name = name;
        this.employeeId = employeeId;
    }

    abstract double calculateSalary();

    void displayDetails() {
        System.out.println("Employee ID: " + employeeId + " | Name: " + name + " | Salary: " + calculateSalary());
    }
}

class PermanentEmployee extends Employee {
    double basicSalary;
    double hra;
    double da;

    PermanentEmployee(String name, int employeeId, double basicSalary, double hra, double da) {
        super(name, employeeId);
        this.basicSalary = basicSalary;
        this.hra = hra;
        this.da = da;
    }

    @Override
    double calculateSalary() {
        return basicSalary + hra + da;
    }
}

class ContractEmployee extends Employee {
    int hoursWorked;
    double hourlyRate;

    ContractEmployee(String name, int employeeId, int hoursWorked, double hourlyRate) {
        super(name, employeeId);
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    @Override
    double calculateSalary() {
        return hoursWorked * hourlyRate;
    }
}

public class Problem1 {
    public static void main(String[] args) {
        Employee emp1 = new PermanentEmployee("Aarav", 101, 50000.0, 10000.0, 5000.0);
        Employee emp2 = new ContractEmployee("Meera", 102, 120, 300.0);

        emp1.displayDetails();
        emp2.displayDetails();
    }
}
