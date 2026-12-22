// Q8. Employee Attendance System

abstract class StaffMember {
    private final String name;
    private final String policyCode;           // cannot change once assigned
    protected final double monthlySalary;
    protected int totalWorkingDays;
    protected int daysPresent;

    StaffMember(String name, String policyCode, double monthlySalary) {
        this.name = name;
        this.policyCode = policyCode;
        this.monthlySalary = monthlySalary;
    }

    void recordAttendance(int totalWorkingDays, int daysPresent) {
        this.totalWorkingDays = totalWorkingDays;
        this.daysPresent = daysPresent;
    }

    int daysAbsent() {
        return totalWorkingDays - daysPresent;
    }

    // different deduction rules
    abstract double calculateDeduction();

    // common report format
    final void generateReport() {
        double deduction = calculateDeduction();
        System.out.println("Report | " + name + " (" + getClass().getSimpleName()
                + ", policy " + policyCode + ")"
                + " | Present: " + daysPresent + "/" + totalWorkingDays
                + " | Deduction: Rs." + deduction
                + " | Net salary: Rs." + (monthlySalary - deduction));
    }
}

class PermanentStaff extends StaffMember {
    PermanentStaff(String name, double salary) { super(name, "PERM-01", salary); }

    @Override
    double calculateDeduction() {
        int unpaid = Math.max(0, daysAbsent() - 2);       // first 2 absences are paid leave
        return unpaid * (monthlySalary / totalWorkingDays);
    }
}

class ContractStaff extends StaffMember {
    ContractStaff(String name, double salary) { super(name, "CONT-01", salary); }

    @Override
    double calculateDeduction() {
        return daysAbsent() * (monthlySalary / totalWorkingDays) * 1.5;   // penalty rate
    }
}

public class Q8_EmployeeAttendance {
    public static void main(String[] args) {
        StaffMember p = new PermanentStaff("Anitha", 30000);
        StaffMember c = new ContractStaff("Bharath", 24000);

        p.recordAttendance(30, 26);       // 4 absent -> 2 unpaid
        c.recordAttendance(30, 27);       // 3 absent

        p.generateReport();
        c.generateReport();
    }
}
