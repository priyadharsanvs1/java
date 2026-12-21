// Q7. Vehicle Rental Management System

class Vehicle {
    private static int totalVehicles = 0;

    private final String registrationNumber;
    private final String vehicleType;

    Vehicle(String registrationNumber, String vehicleType) {
        this.registrationNumber = registrationNumber;
        this.vehicleType = vehicleType;
        totalVehicles++;
    }

    static int getTotalVehicles() {
        return totalVehicles;
    }

    // static: compares two vehicles passed as arguments, not tied to any one object
    static boolean isSameCategory(Vehicle v1, Vehicle v2) {
        return v1.vehicleType.equalsIgnoreCase(v2.vehicleType);
    }

    void display() {
        System.out.println("Reg No: " + registrationNumber + " | Type: " + vehicleType);
    }
}

public class Q7_VehicleRental {
    public static void main(String[] args) {
        Vehicle v1 = new Vehicle("TN37AB1234", "Car");
        Vehicle v2 = new Vehicle("TN38CD5678", "Bike");
        Vehicle v3 = new Vehicle("TN66EF9012", "Car");
        Vehicle v4 = new Vehicle("TN01GH3456", "Truck");

        v1.display();
        v2.display();
        v3.display();
        v4.display();

        System.out.println("Total vehicles registered: " + Vehicle.getTotalVehicles());
        System.out.println("v1 & v3 same category? " + Vehicle.isSameCategory(v1, v3));
        System.out.println("v1 & v2 same category? " + Vehicle.isSameCategory(v1, v2));
    }
}
