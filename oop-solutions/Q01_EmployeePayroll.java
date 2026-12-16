/**
 * Q1. Employee Payroll
 * Demonstrates single inheritance, default/placeholder vs. parameterized
 * constructors, setter-based late initialization, and salary calculation.
 */
public class Q01_EmployeePayroll {

    static class Employee {
        private int id;
        private String name;
        private double basicSalary;

        // Default constructor for placeholder registration before details arrive
        public Employee() {
            this.id = 0;
            this.name = "Pending";
            this.basicSalary = 0.0;
        }

        public Employee(int id, String name, double basicSalary) {
            this.id = id;
            this.name = name;
            this.basicSalary = basicSalary;
        }

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public double getBasicSalary() {
            return basicSalary;
        }

        public void setBasicSalary(double basicSalary) {
            this.basicSalary = basicSalary;
        }

        public void display() {
            System.out.printf("Employee ID: %d | Name: %s | Basic Salary: %.2f%n",
                    id, name, basicSalary);
        }
    }

    static class Manager extends Employee {
        private double bonusPercentage;
        private int teamSize;

        // Placeholder constructor when HR registers a manager with no details yet
        public Manager() {
            super();
            this.bonusPercentage = 0.0;
            this.teamSize = 0;
        }

        public Manager(int id, String name, double basicSalary,
                       double bonusPercentage, int teamSize) {
            super(id, name, basicSalary);
            this.bonusPercentage = bonusPercentage;
            this.teamSize = teamSize;
        }

        public double getBonusPercentage() {
            return bonusPercentage;
        }

        public void setBonusPercentage(double bonusPercentage) {
            this.bonusPercentage = bonusPercentage;
        }

        public int getTeamSize() {
            return teamSize;
        }

        public void setTeamSize(int teamSize) {
            this.teamSize = teamSize;
        }

        public double calculateBonus() {
            return getBasicSalary() * (bonusPercentage / 100.0);
        }

        public double calculateTotalSalary() {
            return getBasicSalary() + calculateBonus();
        }

        @Override
        public void display() {
            super.display();
            System.out.printf("  Role: Manager | Bonus: %.1f%% (%.2f) | Team Size: %d | Total Salary: %.2f%n",
                    bonusPercentage, calculateBonus(), teamSize, calculateTotalSalary());
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Manager Registered with Full Details ===");
        Manager fullManager = new Manager(101, "Ananya Sharma", 85000.0, 20.0, 12);
        fullManager.display();

        System.out.println("\n=== Manager Registered with Placeholder (No Details Yet) ===");
        Manager pendingManager = new Manager();
        pendingManager.display();

        System.out.println("\n=== Updating Placeholder Manager Once HR Details Arrive ===");
        pendingManager.setId(102);
        pendingManager.setName("Rohan Mehta");
        pendingManager.setBasicSalary(72000.0);
        pendingManager.setBonusPercentage(15.0);
        pendingManager.setTeamSize(8);
        pendingManager.display();

        assert Math.abs(fullManager.calculateTotalSalary() - 102000.0) < 1e-6;
        assert Math.abs(pendingManager.calculateTotalSalary() - 82800.0) < 1e-6;
    }
}
