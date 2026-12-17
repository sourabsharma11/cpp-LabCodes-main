class Student {
    private int rollNumber;
    private String name;
    private int mark1;
    private int mark2;
    private int mark3;

    public Student(int rollNumber, String name, int mark1, int mark2, int mark3) {
        this.rollNumber = rollNumber;
        this.name = name;
        this.mark1 = mark1;
        this.mark2 = mark2;
        this.mark3 = mark3;
    }

    public int getRollNumber() {
        return rollNumber;
    }

    public String getName() {
        return name;
    }

    public int getMark1() {
        return mark1;
    }

    public int getMark2() {
        return mark2;
    }

    public int getMark3() {
        return mark3;
    }

    public int calculateTotalMarks() {
        return mark1 + mark2 + mark3;
    }

    public double calculatePercentage() {
        return calculateTotalMarks() / 3.0;
    }

    public char calculateGrade() {
        double percentage = calculatePercentage();
        if (percentage >= 90) {
            return 'A';
        } else if (percentage >= 75) {
            return 'B';
        } else if (percentage >= 60) {
            return 'C';
        } else {
            return 'D';
        }
    }

    public void displayDetails() {
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Name: " + name);
        System.out.println("Total Marks: " + calculateTotalMarks() + " / 300");
        System.out.printf("Percentage: %.1f%%%n", calculatePercentage());
        System.out.println("Grade: " + calculateGrade());
    }
}

public class StudentResultDemo {
    public static void main(String[] args) {
        Student s1 = new Student(101, "Amar", 85, 80, 90);
        s1.displayDetails();
    }
}
