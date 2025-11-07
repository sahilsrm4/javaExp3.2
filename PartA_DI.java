
class Course {
    private String courseName;

    public Course(String courseName) {
        this.courseName = courseName;
    }

    public String getCourseName() {
        return courseName;
    }
}

class Student {
    private String studentName;
    private Course course;

    // Dependency injected via constructor
    public Student(String studentName, Course course) {
        this.studentName = studentName;
        this.course = course;
    }

    public void displayInfo() {
        System.out.println("Student Name: " + studentName);
        System.out.println("Enrolled Course: " + course.getCourseName());
    }
}

public class PartA_DI {
    public void runDIExample() {
        System.out.println("\n=== Part (a): Dependency Injection Simulation ===");
        Course course = new Course("Spring and Hibernate Framework");
        Student student = new Student("Dikshant", course);
        student.displayInfo();
    }
}
