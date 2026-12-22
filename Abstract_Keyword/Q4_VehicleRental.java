// Q4. Vehicle Rental Application

abstract class Vehicle {
    private final String registrationNumber;   // unchanged after registration
    protected final double ratePerDay;

    Vehicle(String registrationNumber, double ratePerDay) {
        this.registrationNumber = registrationNumber;
        this.ratePerDay = ratePerDay;
    }

    String getRegistrationNumber() { return registrationNumber; }

    // category specific charge
    abstract double calculateCharge(int days);

    // common method used for every vehicle: charge + 5% GST
    final double calculateRentalAmount(int days) {
        double charge = calculateCharge(days);
        return charge + charge * 0.05;
    }
}

class Car extends Vehicle {
    Car(String reg, double rate) { super(reg, rate); }

    @Override
    double calculateCharge(int days) {
        return ratePerDay * days + 500;            // + fixed insurance fee
    }
}

class Bike extends Vehicle {
    Bike(String reg, double rate) { super(reg, rate); }

    @Override
    double calculateCharge(int days) {
        double total = ratePerDay * days;
        return days >= 5 ? total * 0.90 : total;   // 10% discount for 5+ days
    }
}

public class Q4_VehicleRental {
    public static void main(String[] args) {
        Vehicle[] fleet = { new Car("TN37AB1234", 2000), new Bike("TN38CD5678", 400) };
        int[] days = { 3, 6 };

        for (int i = 0; i < fleet.length; i++) {
            Vehicle v = fleet[i];
            System.out.println(v.getClass().getSimpleName() + " " + v.getRegistrationNumber()
                    + " | " + days[i] + " days"
                    + " | Charge: " + v.calculateCharge(days[i])
                    + " | Total with GST: " + v.calculateRentalAmount(days[i]));
        }
    }
}
