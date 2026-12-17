abstract class Employee {
    String name;
    int id;

    Employee(String name, int id) {
        this.name = name;
        this.id = id;
    }

    abstract double calculateSalary();
}

class PermanentEmployee extends Employee {
    double monthlySalary;

    PermanentEmployee(String name, int id, double monthlySalary) {
        super(name, id);
        this.monthlySalary = monthlySalary;
    }

    @Override
    double calculateSalary() {
        return monthlySalary;
    }

    double calculateSalary(double bonus) {
        return monthlySalary + bonus;
    }
}

class ContractEmployee extends Employee {
    int hoursWorked;
    double hourlyRate;

    ContractEmployee(String name, int id, int hoursWorked, double hourlyRate) {
        super(name, id);
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    @Override
    double calculateSalary() {
        return hoursWorked * hourlyRate;
    }
}

class CommissionEmployee extends Employee {
    double basePay;
    double salesAmount;
    double commissionRate;

    CommissionEmployee(String name, int id, double basePay, double salesAmount, double commissionRate) {
        super(name, id);
        this.basePay = basePay;
        this.salesAmount = salesAmount;
        this.commissionRate = commissionRate;
    }

    @Override
    double calculateSalary() {
        return basePay + (salesAmount * commissionRate);
    }
}

public class Problem06 {
    public static void main(String[] args) {
        Employee[] staff = {
            new PermanentEmployee("Rohan", 1, 60000.0),
            new ContractEmployee("Meera", 2, 160, 250.0),
            new CommissionEmployee("Kabir", 3, 20000.0, 150000.0, 0.10)
        };

        for (Employee emp : staff) {
            System.out.println("ID: " + emp.id + " | Name: " + emp.name + " | Salary: " + emp.calculateSalary());
        }

        PermanentEmployee perm = new PermanentEmployee("Ananya", 4, 65000.0);
        System.out.println("Permanent with Bonus: " + perm.calculateSalary(5000.0));
    }
}

