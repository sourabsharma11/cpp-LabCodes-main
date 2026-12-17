import java.util.HashSet;
import java.util.Objects;

class WorkshopStudent {
    private int registrationNumber;
    private String name;

    public WorkshopStudent(int registrationNumber, String name) {
        this.registrationNumber = registrationNumber;
        this.name = name;
    }

    public int getRegistrationNumber() {
        return registrationNumber;
    }

    public String getName() {
        return name;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        WorkshopStudent that = (WorkshopStudent) o;
        return registrationNumber == that.registrationNumber;
    }

    @Override
    public int hashCode() {
        return Objects.hash(registrationNumber);
    }

    @Override
    public String toString() {
        return "Reg No: " + registrationNumber + " | Name: " + name;
    }
}

public class WorkshopRegistrationDemo {
    public static void main(String[] args) {
        HashSet<WorkshopStudent> registeredStudents = new HashSet<>();

        WorkshopStudent s1 = new WorkshopStudent(101, "Aman");
        WorkshopStudent s2 = new WorkshopStudent(101, "Salman Khan");
        WorkshopStudent s3 = new WorkshopStudent(102, "Sanam");

        registeredStudents.add(s1);
        registeredStudents.add(s2);
        registeredStudents.add(s3);

        System.out.println("Registered Students:");
        for (WorkshopStudent s : registeredStudents) {
            System.out.println(s);
        }

        WorkshopStudent checkStudent = new WorkshopStudent(101, "Any Name");
        System.out.println("Is Reg No 101 registered? " + registeredStudents.contains(checkStudent));
    }
}
