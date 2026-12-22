// Q7. Smart Home Automation

abstract class Device {
    private final String deviceId;             // constant for the device's life
    private boolean on = false;

    Device(String deviceId) {
        this.deviceId = deviceId;
    }

    // behaviour when switched ON differs per device
    abstract void turnOn();

    // common OFF behaviour
    void turnOff() {
        on = false;
        System.out.println(deviceId + " is OFF.");
    }

    protected void setOn() { on = true; }

    boolean isOn() { return on; }

    // common identification mechanism
    final String identify() {
        return getClass().getSimpleName() + " [" + deviceId + "]";
    }
}

class Light extends Device {
    Light(String id) { super(id); }

    @Override
    void turnOn() {
        setOn();
        System.out.println(identify() + " ON: brightness set to 80%.");
    }
}

class Fan extends Device {
    Fan(String id) { super(id); }

    @Override
    void turnOn() {
        setOn();
        System.out.println(identify() + " ON: speed set to level 3.");
    }
}

class AirConditioner extends Device {
    AirConditioner(String id) { super(id); }

    @Override
    void turnOn() {
        setOn();
        System.out.println(identify() + " ON: cooling to 24 degrees C.");
    }
}

public class Q7_SmartHome {
    public static void main(String[] args) {
        Device[] devices = { new Light("L-01"), new Fan("F-01"), new AirConditioner("AC-01") };

        for (Device d : devices) {
            d.turnOn();
        }
        for (Device d : devices) {
            d.turnOff();
        }
    }
}
