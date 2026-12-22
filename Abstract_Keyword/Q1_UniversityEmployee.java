// Q1. University Employee Management

abstract class Employee {
    private final int employeeId;          // final: cannot change after creation
    private final String name;

    Employee(int employeeId, String name) {
        this.employeeId = employeeId;
        this.name = name;
    }

    // abstract: each category calculates salary differently
    abstract double calculateSalary();

    // common method; final so subclasses cannot change the display format
    final void displayDetails() {
        System.out.println("ID: " + employeeId + " | Name: " + name
                + " | Category: " + getClass().getSimpleName()
                + " | Salary: Rs." + calculateSalary());
    }
}

class TeachingStaff extends Employee {
    private final double basicPay;
    private final double researchAllowance;

    TeachingStaff(int id, String name, double basicPay, double researchAllowance) {
        super(id, name);
        this.basicPay = basicPay;
        this.researchAllowance = researchAllowance;
    }

    @Override
    double calculateSalary() {
        return basicPay + researchAllowance;
    }
}

class AdministrativeStaff extends Employee {
    private final double monthlyPay;
    private final int overtimeHours;

    AdministrativeStaff(int id, String name, double monthlyPay, int overtimeHours) {
        super(id, name);
        this.monthlyPay = monthlyPay;
        this.overtimeHours = overtimeHours;
    }

    @Override
    double calculateSalary() {
        return monthlyPay + overtimeHours * 300;
    }
}

public class Q1_UniversityEmployee {
    public static void main(String[] args) {
        // Employee e = new Employee(1, "X");   // ERROR: Employee is abstract
        Employee t = new TeachingStaff(101, "Dr. Meena", 60000, 8000);
        Employee a = new AdministrativeStaff(201, "Suresh", 30000, 10);

        t.displayDetails();
        a.displayDetails();
    }
}
