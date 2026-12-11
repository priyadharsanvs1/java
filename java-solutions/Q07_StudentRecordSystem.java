class Student {
    int rollNo;
    String name;
    String course;
    double fees;
    String email;

    Student(int rollNo, String name) {
        this(rollNo, name, "General");
    }

    Student(int rollNo, String name, String course) {
        this(rollNo, name, course, 50000.0);
    }

    Student(int rollNo, String name, String course, double fees) {
        this(rollNo, name, course, fees, null);
    }

    Student(int rollNo, String name, String course, double fees, String email) {
        this.rollNo = rollNo;
        this.name = name;
        this.course = course;
        this.fees = fees;
        this.email = (email == null || email.trim().isEmpty())
                ? name.toLowerCase().replace(" ", "") + rollNo + "@college.edu"
                : email;
    }

    Student(Student other) {
        this.rollNo = other.rollNo;
        this.name = other.name;
        this.course = other.course;
        this.fees = other.fees;
        this.email = other.email;
    }

    void display() {
        System.out.printf("Roll: %d | Name: %-12s | Course: %-10s | Fees: %.1f | Email: %s%n",
                rollNo, name, course, fees, email);
    }
}

public class Q07_StudentRecordSystem {
    public static void main(String[] args) {
        Student s1 = new Student(101, "Rohan Verma");
        Student s2 = new Student(102, "Neha Nair", "B.Tech");
        Student s3 = new Student(103, "Arjun Das", "BCA", 62000.0);
        Student s4 = new Student(104, "Sara Khan", "MBA", 85000.0, "sara.k@alumni.org");
        Student s5 = new Student(s3);

        s1.display();
        s2.display();
        s3.display();
        s4.display();
        s5.display();

        System.out.println("\nModifying original s3 after copying to s5...");
        s3.course = "MCA";
        s3.fees = 75000.0;
        s3.name = "Arjun D.";

        System.out.print("Original s3: ");
        s3.display();
        System.out.print("Copied   s5: ");
        s5.display();
    }
}
