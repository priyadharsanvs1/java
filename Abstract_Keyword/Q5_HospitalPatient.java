// Q5. Hospital Patient Management

abstract class Patient {
    private final int patientId;               // unchanged after registration
    private final String name;

    Patient(int patientId, String name) {
        this.patientId = patientId;
        this.name = name;
    }

    abstract double calculateTreatmentCharge();

    // common record format for all patients
    final void displayRecord() {
        System.out.println("Patient ID: " + patientId + " | Name: " + name
                + " | Type: " + getClass().getSimpleName()
                + " | Treatment charge: Rs." + calculateTreatmentCharge());
    }
}

class Inpatient extends Patient {
    private final int daysAdmitted;
    private final double roomRatePerDay;
    private final double medicineCost;

    Inpatient(int id, String name, int days, double roomRate, double medicineCost) {
        super(id, name);
        this.daysAdmitted = days;
        this.roomRatePerDay = roomRate;
        this.medicineCost = medicineCost;
    }

    @Override
    double calculateTreatmentCharge() {
        return daysAdmitted * roomRatePerDay + medicineCost;
    }
}

class Outpatient extends Patient {
    private final double consultationFee;
    private final double testCharges;

    Outpatient(int id, String name, double consultationFee, double testCharges) {
        super(id, name);
        this.consultationFee = consultationFee;
        this.testCharges = testCharges;
    }

    @Override
    double calculateTreatmentCharge() {
        return consultationFee + testCharges;
    }
}

public class Q5_HospitalPatient {
    public static void main(String[] args) {
        Patient p1 = new Inpatient(1, "Ramesh", 4, 3000, 2500);
        Patient p2 = new Outpatient(2, "Sangeetha", 500, 800);

        p1.displayRecord();
        p2.displayRecord();
    }
}
