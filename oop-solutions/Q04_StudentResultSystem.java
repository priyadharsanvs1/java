/**
 * Q4. Student Result System
 * Multilevel inheritance: Person -> Student -> GraduateStudent.
 * Each level initializes and displays only its own fields via super chaining.
 */
public class Q04_StudentResultSystem {

    static class Person {
        private final String name;
        private final int age;

        public Person(String name, int age) {
            this.name = name;
            this.age = age;
        }

        public void display() {
            System.out.printf("Name: %s | Age: %d%n", name, age);
        }
    }

    static class Student extends Person {
        private final String rollNumber;
        private final String department;

        public Student(String name, int age, String rollNumber, String department) {
            super(name, age);
            this.rollNumber = rollNumber;
            this.department = department;
        }

        @Override
        public void display() {
            super.display();
            System.out.printf("Roll No: %s | Department: %s%n", rollNumber, department);
        }
    }

    static class GraduateStudent extends Student {
        private final double cgpa;
        private final String thesisTitle;

        public GraduateStudent(String name, int age, String rollNumber, String department,
                               double cgpa, String thesisTitle) {
            super(name, age, rollNumber, department);
            this.cgpa = cgpa;
            this.thesisTitle = thesisTitle;
        }

        public String getResultClassification() {
            if (cgpa >= 8.5) {
                return "Distinction";
            } else if (cgpa >= 7.0) {
                return "First Class";
            } else {
                return "Pass";
            }
        }

        @Override
        public void display() {
            super.display();
            System.out.printf("CGPA: %.2f | Result: %s | Thesis: %s%n",
                    cgpa, getResultClassification(), thesisTitle);
        }
    }

    public static void main(String[] args) {
        GraduateStudent[] students = {
            new GraduateStudent("Aarav Patel", 23, "GS201", "Computer Science",
                    9.15, "Distributed Consensus Optimization"),
            new GraduateStudent("Meera Iyer", 24, "GS202", "Data Science",
                    7.60, "Time-Series Anomaly Detection"),
            new GraduateStudent("Kabir Verma", 23, "GS203", "Electrical Engineering",
                    6.45, "Smart Grid Load Balancing")
        };

        for (GraduateStudent gs : students) {
            System.out.println("----------------------------------------");
            gs.display();
        }

        assert "Distinction".equals(students[0].getResultClassification());
        assert "First Class".equals(students[1].getResultClassification());
        assert "Pass".equals(students[2].getResultClassification());
    }
}
