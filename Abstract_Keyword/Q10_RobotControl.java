// Q10. Autonomous Robot Control System

abstract class RobotModule {
    private final String moduleId;             // not modifiable after initialization

    RobotModule(String moduleId) {
        this.moduleId = moduleId;
    }

    abstract void initialize();
    abstract void execute();

    // common identification mechanism
    final String identify() {
        return getClass().getSimpleName() + " [" + moduleId + "]";
    }

    // fixed startup sequence for every module
    final void run() {
        System.out.println("--- " + identify() + " ---");
        initialize();
        execute();
    }
}

class NavigationModule extends RobotModule {
    NavigationModule(String id) { super(id); }

    @Override
    void initialize() { System.out.println("Loading map and locking GPS..."); }

    @Override
    void execute() { System.out.println("Planning route: Start -> Gate -> Warehouse."); }
}

class ObjectDetectionModule extends RobotModule {
    ObjectDetectionModule(String id) { super(id); }

    @Override
    void initialize() { System.out.println("Calibrating camera and loading detection model..."); }

    @Override
    void execute() { System.out.println("Detected objects: box, person, pallet."); }
}

class ObstacleAvoidanceModule extends RobotModule {
    ObstacleAvoidanceModule(String id) { super(id); }

    @Override
    void initialize() { System.out.println("Activating ultrasonic and LiDAR sensors..."); }

    @Override
    void execute() { System.out.println("Obstacle ahead at 1.2 m: turning left."); }
}

public class Q10_RobotControl {
    public static void main(String[] args) {
        RobotModule[] modules = {
            new NavigationModule("NAV-1"),
            new ObjectDetectionModule("DET-1"),
            new ObstacleAvoidanceModule("OBS-1")
        };
        for (RobotModule m : modules) {
            m.run();
        }
    }
}
