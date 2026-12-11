import java.util.Arrays;

final class Booking {
    private final String guestName;
    private final int roomNumber;
    private final String[] services;

    Booking(String guestName, int roomNumber, String[] services) {
        this.guestName = guestName;
        this.roomNumber = roomNumber;
        this.services = (services == null) ? new String[0] : Arrays.copyOf(services, services.length);
    }

    Booking(Booking other) {
        this(other.guestName, other.roomNumber, other.services);
    }

    String getGuestName() {
        return guestName;
    }

    int getRoomNumber() {
        return roomNumber;
    }

    String[] getServices() {
        return Arrays.copyOf(services, services.length);
    }

    @Override
    public String toString() {
        return "Booking{guest='" + guestName + "', room=" + roomNumber
                + ", services=" + Arrays.toString(services) + "}";
    }
}

public class Q08_ImmutableBooking {
    public static void main(String[] args) {
        String[] requested = { "Breakfast", "Spa", "Airport Pickup" };
        Booking b1 = new Booking("Vikram", 304, requested);
        Booking b2 = new Booking(b1);

        System.out.println("Initial b1: " + b1);

        // Attempt 1: mutate the original array passed to constructor
        requested[0] = "TAMPERED";
        System.out.println("After modifying caller array: " + b1);

        // Attempt 2: mutate the array returned by getter
        String[] fromGetter = b1.getServices();
        fromGetter[1] = "FREE_SUITE";
        System.out.println("After modifying getter array: " + b1);

        System.out.println("Copy b2 still matches:        " + b2);
    }
}
