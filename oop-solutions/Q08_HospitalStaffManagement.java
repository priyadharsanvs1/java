import java.util.List;

/**
 * Q8. Hospital Staff Management
 * Hierarchical inheritance with polymorphic payroll computation across
 * Doctor, Nurse, and Technician subclasses.
 */
public class Q08_HospitalStaffManagement {

    static abstract class Staff {
        private final String id;
        private final String name;
        private final double salary;

        protected Staff(String id, String name, double salary) {
            this.id = id;
            this.name = name;
            this.salary = salary;
        }

        public String getId() {
            return id;
        }

        public String getName() {
            return name;
        }

        public double getSalary() {
            return salary;
        }

        public abstract double calculatePay();

        public abstract String roleDetails();
    }

    static class Doctor extends Staff {
        private final String specialization;
        private final double consultationFee;
        private final int patientsSeen;

        public Doctor(String id, String name, double salary,
                      String specialization, double consultationFee, int patientsSeen) {
            super(id, name, salary);
            this.specialization = specialization;
            this.consultationFee = consultationFee;
            this.patientsSeen = patientsSeen;
        }

        @Override
        public double calculatePay() {
            return getSalary() + (consultationFee * patientsSeen);
        }

        @Override
        public String roleDetails() {
            return String.format("Doctor (%s) | Fee %.2f x %d patients",
                    specialization, consultationFee, patientsSeen);
        }
    }

    static class Nurse extends Staff {
        private final String shift;
        private final String wardNumber;
        private final double nightShiftAllowance;

        public Nurse(String id, String name, double salary,
                     String shift, String wardNumber, double nightShiftAllowance) {
            super(id, name, salary);
            this.shift = shift;
            this.wardNumber = wardNumber;
            this.nightShiftAllowance = nightShiftAllowance;
        }

        @Override
        public double calculatePay() {
            boolean isNightShift = "Night".equalsIgnoreCase(shift);
            return getSalary() + (isNightShift ? nightShiftAllowance : 0.0);
        }

        @Override
        public String roleDetails() {
            return String.format("Nurse (Shift: %s, Ward: %s)", shift, wardNumber);
        }
    }

    static class Technician extends Staff {
        private final String labName;
        private final int certifications;
        private final double bonusPerCertification;

        public Technician(String id, String name, double salary,
                          String labName, int certifications, double bonusPerCertification) {
            super(id, name, salary);
            this.labName = labName;
            this.certifications = certifications;
            this.bonusPerCertification = bonusPerCertification;
        }

        @Override
        public double calculatePay() {
            return getSalary() + (certifications * bonusPerCertification);
        }

        @Override
        public String roleDetails() {
            return String.format("Technician (Lab: %s, Certs: %d)", labName, certifications);
        }
    }

    public static void main(String[] args) {
        List<Staff> roster = List.of(
                new Doctor("D-101", "Dr. Arvind Kulkarni", 120000.0, "Cardiology", 800.0, 35),
                new Nurse("N-204", "Sneha Thomas", 45000.0, "Night", "ICU-2", 6000.0),
                new Nurse("N-205", "Pooja Das", 45000.0, "Day", "Ward-4", 6000.0),
                new Technician("T-309", "Vikram Joshi", 40000.0, "Radiology", 3, 2500.0)
        );

        System.out.println("=== Hospital Monthly Payroll Report ===");
        double totalPayroll = 0.0;
        for (Staff member : roster) {
            double pay = member.calculatePay();
            totalPayroll += pay;
            System.out.printf("[%s] %-20s | Base: %9.2f | Total Pay: %9.2f | %s%n",
                    member.getId(), member.getName(), member.getSalary(), pay, member.roleDetails());
        }
        System.out.printf("%nTotal Hospital Payroll: %.2f%n", totalPayroll);

        assert Math.abs(roster.get(0).calculatePay() - 148000.0) < 1e-6;
        assert Math.abs(roster.get(1).calculatePay() - 51000.0) < 1e-6;
        assert Math.abs(roster.get(2).calculatePay() - 45000.0) < 1e-6;
        assert Math.abs(roster.get(3).calculatePay() - 47500.0) < 1e-6;
    }
}
