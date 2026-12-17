import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

class DirectoryEmployee {
    private int id;
    private String name;
    private String department;
    private double salary;

    public DirectoryEmployee(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public double getSalary() {
        return salary;
    }

    @Override
    public String toString() {
        return id + " | " + name + " | " + department + " | " + salary;
    }
}

public class EmployeeDirectoryDemo {
    public static void main(String[] args) {
        ArrayList<DirectoryEmployee> employees = new ArrayList<>();
        employees.add(new DirectoryEmployee(101, "Sachin", "IT", 75000));
        employees.add(new DirectoryEmployee(102, "Virat", "HR", 55000));
        employees.add(new DirectoryEmployee(103, "Mahendra", "IT", 90000));
        employees.add(new DirectoryEmployee(104, "Rohit", "Finance", 82000));

        Collections.sort(employees, Comparator.comparingDouble(DirectoryEmployee::getSalary));
        System.out.println("Sorted by Salary (Ascending):");
        for (DirectoryEmployee e : employees) {
            System.out.println(e);
        }

        Collections.sort(employees, Comparator.comparing(DirectoryEmployee::getName));
        System.out.println("\nSorted by Name (Alphabetical):");
        for (DirectoryEmployee e : employees) {
            System.out.println(e);
        }

        System.out.println("\nIT Department Employees:");
        for (DirectoryEmployee e : employees) {
            if (e.getDepartment().equalsIgnoreCase("IT")) {
                System.out.println(e);
            }
        }

        Collections.sort(employees, Comparator.comparingDouble(DirectoryEmployee::getSalary).reversed());
        System.out.println("\nTop 3 Highest-Paid Employees:");
        for (int i = 0; i < Math.min(3, employees.size()); i++) {
            System.out.println(employees.get(i));
        }
    }
}
