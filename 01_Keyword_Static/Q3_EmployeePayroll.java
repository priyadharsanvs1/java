// Q3. Employee Payroll Management

class Employee {
    private static int nextId = 1001;     // first ID
    private static int totalEmployees = 0;

    private final int id;
    private final String name;
    private final double salary;

    Employee(String name, double salary) {
        this.id = nextId++;               // unique sequential ID
        this.name = name;
        this.salary = salary;
        totalEmployees++;
    }

    static int getTotalEmployees() {
        return totalEmployees;
    }

    void display() {
        System.out.println("ID: " + id + " | Name: " + name + " | Salary: " + salary);
    }
}

public class Q3_EmployeePayroll {
    public static void main(String[] args) {
        Employee e1 = new Employee("Kumar", 45000);
        Employee e2 = new Employee("Lakshmi", 52000);
        Employee e3 = new Employee("Mohan", 38000);
        Employee e4 = new Employee("Nisha", 61000);
        Employee e5 = new Employee("Omar", 47500);

        e1.display();
        e2.display();
        e3.display();
        e4.display();
        e5.display();

        System.out.println("Total employees: " + Employee.getTotalEmployees());
    }
}
