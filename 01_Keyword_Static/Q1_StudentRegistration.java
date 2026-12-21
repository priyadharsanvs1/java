// Q1. University Student Registration System

class Student {
    private static int totalRegistrations = 0;   // shared by all students

    private final int studentId;
    private final String name;

    Student(int studentId, String name) {
        this.studentId = studentId;
        this.name = name;
        totalRegistrations++;                      // auto-increment on every new object
    }

    // static: callable without creating a Student object
    static int getTotalRegistrations() {
        return totalRegistrations;
    }

    void display() {
        System.out.println("ID: " + studentId + " | Name: " + name);
    }
}

public class Q1_StudentRegistration {
    public static void main(String[] args) {
        System.out.println("Registrations before: " + Student.getTotalRegistrations());

        Student s1 = new Student(101, "Arun");
        Student s2 = new Student(102, "Bhavana");
        Student s3 = new Student(103, "Charan");
        Student s4 = new Student(104, "Divya");

        s1.display();
        s2.display();
        s3.display();
        s4.display();

        System.out.println("Total registrations: " + Student.getTotalRegistrations());
    }
}
