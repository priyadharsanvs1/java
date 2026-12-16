/**
 * Q3. Vehicle Rental
 * Demonstrates constructor overloading (parameterized, default placeholder, and copy),
 * constructor execution order, and polymorphic rent calculation with AC surcharge.
 *
 * ANSWER (in comments): When a Car is created, whose setup runs first, and why?
 * -> Vehicle's constructor (setup) runs FIRST, before Car's constructor body executes.
 * -> Why: In Java, every subclass constructor must invoke its superclass constructor
 *    (explicitly via `super(...)` or implicitly via `super()`) as its very first step.
 *    A Car "is-a" Vehicle, so the Vehicle base state (registrationNumber, brand,
 *    rentPerDay) must be completely initialized and valid before Car adds or relies
 *    on its own fields (seats, hasAC).
 */
public class Q03_VehicleRental {

    static class Vehicle {
        private String registrationNumber;
        private String brand;
        private double rentPerDay;

        // Placeholder constructor
        public Vehicle() {
            System.out.println("[Build] Vehicle() placeholder constructor");
            this.registrationNumber = "UNASSIGNED";
            this.brand = "Unknown";
            this.rentPerDay = 0.0;
        }

        // Fully specified constructor
        public Vehicle(String registrationNumber, String brand, double rentPerDay) {
            System.out.println("[Build] Vehicle(full) constructor for " + registrationNumber);
            this.registrationNumber = registrationNumber;
            this.brand = brand;
            this.rentPerDay = rentPerDay;
        }

        // Copy constructor
        public Vehicle(Vehicle other) {
            System.out.println("[Build] Vehicle(copy) constructor from " + other.registrationNumber);
            this.registrationNumber = other.registrationNumber;
            this.brand = other.brand;
            this.rentPerDay = other.rentPerDay;
        }

        public double getRentPerDay() {
            return rentPerDay;
        }

        public double calculateRent(int days) {
            if (days < 0) {
                throw new IllegalArgumentException("Days cannot be negative");
            }
            return rentPerDay * days;
        }

        public void display() {
            System.out.printf("Vehicle[%s] | Brand: %s | Rent/Day: %.2f%n",
                    registrationNumber, brand, rentPerDay);
        }
    }

    static class Car extends Vehicle {
        private int seats;
        private boolean hasAC;

        // Placeholder constructor
        public Car() {
            super();
            System.out.println("[Build] Car() placeholder constructor");
            this.seats = 4;
            this.hasAC = false;
        }

        // Fully specified constructor
        public Car(String registrationNumber, String brand, double rentPerDay,
                   int seats, boolean hasAC) {
            super(registrationNumber, brand, rentPerDay);
            System.out.println("[Build] Car(full) constructor for " + registrationNumber);
            this.seats = seats;
            this.hasAC = hasAC;
        }

        // Clone / copy constructor for a new branch
        public Car(Car other) {
            super(other);
            System.out.println("[Build] Car(copy) constructor");
            this.seats = other.seats;
            this.hasAC = other.hasAC;
        }

        @Override
        public double calculateRent(int days) {
            double baseRent = super.calculateRent(days);
            return hasAC ? baseRent * 1.10 : baseRent; // 10% surcharge for AC cars
        }

        @Override
        public void display() {
            super.display();
            System.out.printf("  Car Details -> Seats: %d | AC: %s%n",
                    seats, hasAC ? "Yes (+10% surcharge)" : "No");
        }
    }

    public static void main(String[] args) {
        System.out.println("1) Creating fully specified AC Car:");
        Car acSedan = new Car("KA-01-AB-1234", "Honda City", 2000.0, 5, true);
        acSedan.display();
        System.out.printf("  5-day rent: %.2f%n%n", acSedan.calculateRent(5));

        System.out.println("2) Creating placeholder Car:");
        Car placeholder = new Car();
        placeholder.display();
        System.out.printf("  5-day rent: %.2f%n%n", placeholder.calculateRent(5));

        System.out.println("3) Cloning Car for new branch:");
        Car clonedCar = new Car(acSedan);
        clonedCar.display();
        System.out.printf("  3-day rent: %.2f%n", clonedCar.calculateRent(3));

        assert Math.abs(acSedan.calculateRent(5) - 11000.0) < 1e-6;
        assert Math.abs(clonedCar.calculateRent(3) - 6600.0) < 1e-6;
    }
}
