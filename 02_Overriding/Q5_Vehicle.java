// Q5. Vehicle control - access modifiers, final, runtime polymorphism

class Vehicle {
    protected void startEngine() {
        System.out.println("Vehicle engine started");
    }

    protected double calculateMileage() {
        return 0;
    }

    public void displayVehicleDetails() {
        System.out.println("Generic vehicle");
    }

    public final void serviceVehicle() {
        System.out.println("Vehicle serviced (common procedure, cannot be changed)");
    }
}

class PetrolCar extends Vehicle {
    @Override
    protected void startEngine() {                    // protected -> protected (same level)
        System.out.println("Petrol engine ignition started");
    }

    @Override
    public double calculateMileage() {                // protected -> public (widened, valid)
        return 18.5;                                  // km/litre
    }

    @Override
    public void displayVehicleDetails() {             // public -> public
        System.out.println("PetrolCar | mileage " + calculateMileage() + " km/litre");
    }
}

class ElectricCar extends Vehicle {
    @Override
    public void startEngine() {                       // protected -> public (widened)
        System.out.println("Electric motor activated");
    }

    @Override
    protected double calculateMileage() {
        return 6.2;                                   // km/kWh
    }

    @Override
    public void displayVehicleDetails() {
        System.out.println("ElectricCar | mileage " + calculateMileage() + " km/kWh");
    }
}

class HybridCar extends Vehicle {
    @Override
    protected void startEngine() {
        System.out.println("Hybrid: electric motor on, petrol engine ready");
    }

    @Override
    protected double calculateMileage() {
        return 25.0;                                  // combined figure, km/litre-equivalent
    }

    @Override
    public void displayVehicleDetails() {
        System.out.println("HybridCar | combined mileage " + calculateMileage() + " km/l-eq");
    }
}

public class Q5_Vehicle {
    public static void main(String[] args) {
        Vehicle[] vehicles = { new PetrolCar(), new ElectricCar(), new HybridCar() };

        for (Vehicle v : vehicles) {                  // runtime polymorphism
            v.startEngine();                          // protected: OK here (same package)
            System.out.println("Mileage: " + v.calculateMileage());
            v.displayVehicleDetails();                // public: accessible from anywhere
            v.serviceVehicle();                       // final: same for every vehicle
            System.out.println();
        }
    }
}

/* ---------------------------------------------------------------
   Evaluation of the proposed changes

   | # | Base -> Derived                                   | Valid? | Rule |
   |---|---------------------------------------------------|--------|------|
   | 1 | protected startEngine() -> private               | NO     | Cannot reduce access (private < protected) |
   | 2 | protected calculateMileage() -> public           | YES    | Access may be widened |
   | 3 | public displayVehicleDetails() -> protected      | NO     | Cannot reduce access (protected < public) |
   | 4 | public final serviceVehicle() -> redefined       | NO     | A final method cannot be overridden |

   Corrections
   1. Use protected (or public):   protected void startEngine() { ... }
   2. Already valid.
   3. Keep it public:              public void displayVehicleDetails() { ... }
   4. Remove the redefinition; the subclass inherits serviceVehicle().
      If different behaviour is needed, remove 'final' in the base class, or add
      a new method with a different name.

   Why Java allows widening but rejects narrowing
      Liskov Substitution Principle: a Vehicle reference may point to any subclass
      object, and callers rely on every Vehicle method being at least as accessible
      as declared in Vehicle. Widening never breaks a caller; narrowing would make
      v.displayVehicleDetails() legal at compile time (the reference type is
      Vehicle) yet inaccessible at runtime on the actual object.
      Order: private < default < protected < public.

   Effect of 'final'
      final on a method: no subclass can override it (serviceVehicle() always runs
      the base logic). final on a class: no subclass at all. Trying to override gives:
      "serviceVehicle() in X cannot override serviceVehicle() in Vehicle;
       overridden method is final".
   --------------------------------------------------------------- */
