class Vehicle {
    String type;

    static {
        System.out.println("1. Vehicle static block");
    }

    {
        System.out.println("3. Vehicle instance block");
    }

    Vehicle(String type) {
        this.type = type;
        System.out.println("4. Vehicle(String) constructor -> calling describe() now:");
        describe();
    }

    void describe() {
        System.out.println("   Vehicle describe(): type=" + type);
    }
}

class Car extends Vehicle {
    int doors = 4;
    String label = "Sedan";

    static {
        System.out.println("2. Car static block");
    }

    {
        System.out.println("5. Car instance block (doors=" + doors + ", label=" + label + ")");
    }

    Car() {
        this(4);
        System.out.println("7. Car() no-arg constructor finished");
    }

    Car(int doors) {
        super("Generic");
        this.doors = doors;
        System.out.println("6. Car(int) constructor -> now doors=" + this.doors + ", label=" + label);
    }

    @Override
    void describe() {
        // When Vehicle's constructor invokes this, Car's field initializers (doors=4, label="Sedan")
        // have NOT executed yet, so doors is 0 and label is null!
        System.out.println("   Car.describe() -> type=" + type + ", doors=" + doors + ", label=" + label);
    }
}

// Refactored version: constructors never call overridable methods.
class SafeVehicle {
    private final String type;

    SafeVehicle(String type) {
        this.type = type;
        logBaseInit();
    }

    private void logBaseInit() {
        System.out.println("SafeVehicle initialized: type=" + type);
    }

    String getType() {
        return type;
    }

    void describe() {
        System.out.println("SafeVehicle: type=" + type);
    }
}

class SafeCar extends SafeVehicle {
    private final int doors;
    private final String label = "Sedan";

    SafeCar() {
        this(4);
    }

    SafeCar(int doors) {
        super("Generic");
        this.doors = doors;
    }

    @Override
    void describe() {
        System.out.println("SafeCar.describe() -> type=" + getType() + ", doors=" + doors + ", label=" + label);
    }
}

public class Q09_InitOrderTracer {
    public static void main(String[] args) {
        System.out.println("=== First new Car() ===");
        Car c1 = new Car();
        System.out.println("After construction:");
        c1.describe();

        System.out.println("\n=== Second new Car() (static blocks do NOT re-run) ===");
        Car c2 = new Car();
        c2.describe();

        System.out.println("\n=== Refactored SafeCar ===");
        SafeCar safe = new SafeCar();
        safe.describe();
    }
}
