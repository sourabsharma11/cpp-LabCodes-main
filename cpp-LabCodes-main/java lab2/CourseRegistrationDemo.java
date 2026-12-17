import java.util.ArrayList;
import java.util.HashMap;

class Course {
    private String courseCode;
    private String courseName;
    private int maxCapacity;

    public Course(String courseCode, String courseName, int maxCapacity) {
        this.courseCode = courseCode;
        this.courseName = courseName;
        this.maxCapacity = maxCapacity;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public String getCourseName() {
        return courseName;
    }

    public int getMaxCapacity() {
        return maxCapacity;
    }
}

class CollegeStudent {
    private int studentId;
    private String name;

    public CollegeStudent(int studentId, String name) {
        this.studentId = studentId;
        this.name = name;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return studentId + " - " + name;
    }
}

public class CourseRegistrationDemo {
    private HashMap<String, Course> courses = new HashMap<>();
    private HashMap<String, ArrayList<CollegeStudent>> registrations = new HashMap<>();

    public void addCourse(Course course) {
        courses.put(course.getCourseCode(), course);
        registrations.putIfAbsent(course.getCourseCode(), new ArrayList<>());
    }

    public void registerStudent(String courseCode, CollegeStudent student) {
        Course course = courses.get(courseCode);
        if (course == null) {
            System.out.println("Course not found.");
            return;
        }

        ArrayList<CollegeStudent> enrolled = registrations.get(courseCode);
        for (CollegeStudent s : enrolled) {
            if (s.getStudentId() == student.getStudentId()) {
                System.out.println("Student " + student.getName() + " is already registered in " + courseCode);
                return;
            }
        }

        if (enrolled.size() >= course.getMaxCapacity()) {
            System.out.println("Course " + courseCode + " is full.");
            return;
        }

        enrolled.add(student);
        System.out.println("Registered " + student.getName() + " in " + courseCode);
    }

    public void displayEnrolledStudents(String courseCode) {
        ArrayList<CollegeStudent> enrolled = registrations.get(courseCode);
        if (enrolled == null) {
            System.out.println("Course not found.");
            return;
        }
        System.out.println("Students in " + courseCode + ":");
        for (CollegeStudent s : enrolled) {
            System.out.println(s);
        }
    }

    public static void main(String[] args) {
        CourseRegistrationDemo system = new CourseRegistrationDemo();
        system.addCourse(new Course("CS101", "Java Programming", 2));
        system.addCourse(new Course("CS102", "DBMS", 2));

        CollegeStudent s1 = new CollegeStudent(1, "Riya");
        CollegeStudent s2 = new CollegeStudent(2, "Kaavyansh");
        CollegeStudent s3 = new CollegeStudent(3, "Anand");

        system.registerStudent("CS101", s1);
        system.registerStudent("CS101", s1);
        system.registerStudent("CS101", s2);
        system.registerStudent("CS101", s3);
        system.registerStudent("CS102", s1);

        system.displayEnrolledStudents("CS101");
    }
}
