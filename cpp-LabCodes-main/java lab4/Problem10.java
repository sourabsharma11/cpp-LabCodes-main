class InvalidAgeException extends Exception {
    InvalidAgeException(String message) {
        super(message);
    }
}

class Student {
    String name;
    int age;

    Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void checkEligibility() throws InvalidAgeException {
        if (age < 18) {
            throw new InvalidAgeException(name + " is under 18 and not eligible.");
        }
        System.out.println(name + ": Student is Eligible");
    }
}

public class Problem10 {
    public static void main(String[] args) {
        Student s1 = new Student("Rohan", 16);
        Student s2 = new Student("Ananya", 20);

        try {
            s1.checkEligibility();
        } catch (InvalidAgeException e) {
            System.out.println("Exception Caught: " + e.getMessage());
        }

        try {
            s2.checkEligibility();
        } catch (InvalidAgeException e) {
            System.out.println("Exception Caught: " + e.getMessage());
        }
    }
}
