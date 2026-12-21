// Q4. Application Configuration Management

class AppConfig {
    static final String APP_NAME;
    static final double VERSION;
    static final int MAX_SESSIONS;

    // static block: runs ONCE, when the class is loaded
    static {
        System.out.println("[static block] Loading configuration...");
        APP_NAME = "SmartApp";
        VERSION = 2.5;
        MAX_SESSIONS = 100;
    }

    static void displayConfig() {
        System.out.println("App: " + APP_NAME + " | Version: " + VERSION
                + " | Max sessions: " + MAX_SESSIONS);
    }

    // static: no AppConfig object required
    static boolean supportsVersion(double v) {
        return v <= VERSION;
    }
}

public class Q4_AppConfiguration {
    public static void main(String[] args) {
        System.out.println("main started (AppConfig not loaded yet)");
        AppConfig.displayConfig();                       // triggers class loading
        AppConfig.displayConfig();                       // static block does NOT run again
        System.out.println("Supports 2.0? " + AppConfig.supportsVersion(2.0));
        System.out.println("Supports 3.1? " + AppConfig.supportsVersion(3.1));
    }
}
