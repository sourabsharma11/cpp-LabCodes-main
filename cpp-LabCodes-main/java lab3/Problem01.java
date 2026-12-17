class Person {
    String name;
    int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
        System.out.println("Person constructor executed");
    }
}

class Employee extends Person {
    int empId;
    double salary;

    Employee(String name, int age, int empId, double salary) {
        super(name, age);
        this.empId = empId;
        this.salary = salary;
        System.out.println("Employee constructor executed");
    }
}

class Developer extends Employee {
    String programmingLanguage;
    String projectName;

    Developer(String name, int age, int empId, double salary, String programmingLanguage, String projectName) {
        super(name, age, empId, salary);
        this.programmingLanguage = programmingLanguage;
        this.projectName = projectName;
        System.out.println("Developer constructor executed");
    }

    void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Employee ID: " + empId);
        System.out.println("Salary: " + salary);
        System.out.println("Language: " + programmingLanguage);
        System.out.println("Project: " + projectName);
    }
}

public class Problem01 {
    public static void main(String[] args) {
        Developer dev = new Developer("Aarav", 28, 101, 85000.0, "Java", "Cloud Migration");
        System.out.println("--- Developer Details ---");
        dev.displayDetails();
    }
}
