class Vehicle {
    final String plate;
    final String type; // BIKE, CAR, SUV
    final String ownerName;

    Vehicle(String plate) {
        this(plate, "CAR");
    }

    Vehicle(String plate, String type) {
        this(plate, type, "Walk-in");
    }

    Vehicle(String plate, String type, String ownerName) {
        this.plate = plate;
        this.type = type.toUpperCase();
        this.ownerName = ownerName;
    }

    Vehicle(Vehicle other) {
        this(other.plate, other.type, other.ownerName);
    }
}

class ParkingTicket {
    static final int VALET = 1;
    static final int COVERED = 2;
    static final int EV_CHARGING = 4;

    private final Vehicle vehicle;
    private final int extras;

    ParkingTicket(Vehicle vehicle, int extras) {
        this.vehicle = new Vehicle(vehicle);
        this.extras = extras;
    }

    // Hourly rate in paise selected using ternary operator
    private long hourlyRatePaise() {
        return vehicle.type.equals("BIKE") ? 2000L
             : vehicle.type.equals("SUV")  ? 6000L
             : 4000L; // CAR default
    }

    private long extrasFeePaise() {
        long fee = 0;
        if ((extras & VALET) != 0) {
            fee += 5000L;       // Rs. 50.00
        }
        if ((extras & COVERED) != 0) {
            fee += 3000L;       // Rs. 30.00
        }
        if ((extras & EV_CHARGING) != 0) {
            fee += 7500L;       // Rs. 75.00
        }
        return fee;
    }

    long calculateFee(int hours) {
        if (hours < 0) {
            throw new IllegalArgumentException("Hours cannot be negative");
        }
        long billableHours = Math.max(1, hours);
        return billableHours * hourlyRatePaise() + extrasFeePaise();
    }

    // Minutes rounded up to nearest 30-min slab using integer arithmetic (minimum 30 mins)
    long calculateFee(long minutes) {
        if (minutes < 0) {
            throw new IllegalArgumentException("Minutes cannot be negative");
        }
        long halfHours = Math.max(1L, (minutes + 29L) / 30L);
        long basePaise = (halfHours * hourlyRatePaise() + 1L) / 2L;
        return basePaise + extrasFeePaise();
    }

    long calculateFee(long entryEpochMinutes, long exitEpochMinutes) {
        if (exitEpochMinutes < entryEpochMinutes) {
            throw new IllegalArgumentException("Exit time before entry time");
        }
        return calculateFee(exitEpochMinutes - entryEpochMinutes);
    }

    long calculateFee(long entryEpochMinutes, long exitEpochMinutes, String discountCode) {
        long raw = calculateFee(entryEpochMinutes, exitEpochMinutes);
        int discountPct = 0;
        if ("SAVE10".equalsIgnoreCase(discountCode)) {
            discountPct = 10;
        } else if ("VIP25".equalsIgnoreCase(discountCode)) {
            discountPct = 25;
        }
        long discount = (raw * discountPct + 50L) / 100L;
        return raw - discount;
    }

    static String formatRupees(long paise) {
        long rs = paise / 100L;
        long p = paise % 100L;
        return "Rs. " + rs + "." + (p < 10 ? "0" + p : p);
    }

    String describeExtras() {
        StringBuilder sb = new StringBuilder();
        if ((extras & VALET) != 0) sb.append("VALET ");
        if ((extras & COVERED) != 0) sb.append("COVERED ");
        if ((extras & EV_CHARGING) != 0) sb.append("EV ");
        return sb.length() == 0 ? "NONE" : sb.toString().trim();
    }

    Vehicle getVehicle() {
        return vehicle;
    }
}

public class Q15_ParkingLotFeeSystem {
    public static void main(String[] args) {
        Vehicle v1 = new Vehicle("KA-01-AB-1234");
        Vehicle v2 = new Vehicle("KA-05-XY-9988", "BIKE");
        Vehicle v3 = new Vehicle("MH-12-CD-4567", "SUV", "Riya Patel");
        Vehicle v4 = new Vehicle("DL-03-EF-7777", "CAR", "Dev Mehta");
        Vehicle v5 = new Vehicle(v3); // copy constructor

        ParkingTicket t1 = new ParkingTicket(v1, 0);
        ParkingTicket t2 = new ParkingTicket(v2, ParkingTicket.COVERED);
        ParkingTicket t3 = new ParkingTicket(v3, ParkingTicket.VALET | ParkingTicket.COVERED);
        ParkingTicket t4 = new ParkingTicket(v4, ParkingTicket.EV_CHARGING);
        ParkingTicket t5 = new ParkingTicket(v5, ParkingTicket.VALET | ParkingTicket.EV_CHARGING);

        long f1 = t1.calculateFee(3);                    // 3 hours
        long f2 = t2.calculateFee(75L);                  // 75 mins -> 3 half-hours
        long f3 = t3.calculateFee(1000L, 1185L);         // 185 mins
        long f4 = t4.calculateFee(500L, 620L, "SAVE10"); // 120 mins with 10% off
        long f5 = t5.calculateFee(2000L, 2300L, "VIP25");// 300 mins with 25% off

        ParkingTicket[] tickets = { t1, t2, t3, t4, t5 };
        long[] fees = { f1, f2, f3, f4, f5 };

        for (int i = 0; i < tickets.length; i++) {
            Vehicle v = tickets[i].getVehicle();
            System.out.printf("%-14s | %-4s | %-10s | extras=%-14s | fee=%s%n",
                    v.plate, v.type, v.ownerName, tickets[i].describeExtras(),
                    ParkingTicket.formatRupees(fees[i]));
        }
    }
}
