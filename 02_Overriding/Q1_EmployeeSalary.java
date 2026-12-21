// Q1. Employee salary - overriding a protected method

class Employee {
    protected int employeeId;
    protected String employeeName;

    Employee(int employeeId, String employeeName) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
    }

    protected double calculateSalary() {
        return 0;
    }

    void show() {
        System.out.println("ID: " + employeeId + " | " + employeeName
                + " | Salary: Rs." + calculateSalary());
    }
}

class PermanentEmployee extends Employee {
    private final double basic;

    PermanentEmployee(int id, String name, double basic) {
        super(id, name);
        this.basic = basic;
    }

    // same access (protected) -> valid override
    @Override
    protected double calculateSalary() {
        return basic + (0.20 * basic) + (0.10 * basic);   // Basic + 20% HRA + 10% DA
    }
}

class ContractEmployee extends Employee {
    private final int workingDays;
    private final double dailyWage;

    ContractEmployee(int id, String name, int workingDays, double dailyWage) {
        super(id, name);
        this.workingDays = workingDays;
        this.dailyWage = dailyWage;
    }

    // public is WIDER than protected -> also valid override
    @Override
    public double calculateSalary() {
        return workingDays * dailyWage;
    }
}

class Intern extends Employee {
    Intern(int id, String name) {
        super(id, name);
    }

    @Override
    protected double calculateSalary() {
        return 12000;                                      // fixed stipend
    }
}

public class Q1_EmployeeSalary {
    public static void main(String[] args) {
        Employee e;                                        // base-class reference

        e = new PermanentEmployee(1, "Arjun", 50000);
        e.show();

        e = new ContractEmployee(2, "Bala", 22, 1500);
        e.show();

        e = new Intern(3, "Chitra");
        e.show();

        // Runtime polymorphism: the same call, different behaviour
        Employee[] all = {
            new PermanentEmployee(4, "Deepa", 40000),
            new ContractEmployee(5, "Eswar", 20, 1200),
            new Intern(6, "Farah")
        };
        for (Employee emp : all) {
            System.out.println(emp.employeeName + " -> " + emp.calculateSalary());
        }
    }
}

/* ---------------------------------------------------------------
   Theory (what if the access modifier changes?)

   1. PermanentEmployee.calculateSalary() made private
      -> NOT valid overriding. Compile-time error:
         "attempting to assign weaker access privileges; was protected".

   2. Changed to public
      -> VALID. public is wider than protected (see ContractEmployee above).

   3. Can the derived class use a more restrictive modifier?
      -> No. It may keep the same access or widen it, never narrow it.

   4. Justification (Liskov Substitution Principle)
      A subclass object must be usable wherever the base type is expected.
      Code written against Employee may call calculateSalary() because it is
      accessible there. If a subclass hid it (private/less accessible), the
      call through an Employee reference would break, so Java forbids it.
      Order of access: private < default(package) < protected < public.
   --------------------------------------------------------------- */
