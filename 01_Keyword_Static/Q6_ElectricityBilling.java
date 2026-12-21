// Q6. Electricity Billing System

class Consumer {
    private static double pricePerUnit = 5.50;   // Rs. per unit, common to all

    private final int consumerNumber;
    private final int units;

    Consumer(int consumerNumber, int units) {
        this.consumerNumber = consumerNumber;
        this.units = units;
    }

    static void setPricePerUnit(double price) {
        pricePerUnit = price;
    }

    // static: bill for any units, no Consumer object needed
    static double calculateBill(int units) {
        return units * pricePerUnit;
    }

    void display() {
        System.out.println("Consumer " + consumerNumber + " | Units: " + units
                + " | Bill: Rs." + calculateBill(units));
    }
}

public class Q6_ElectricityBilling {
    public static void main(String[] args) {
        Consumer c1 = new Consumer(501, 120);
        Consumer c2 = new Consumer(502, 250);
        Consumer c3 = new Consumer(503, 80);

        System.out.println("--- Rate Rs.5.50 per unit ---");
        c1.display();
        c2.display();
        c3.display();

        Consumer.setPricePerUnit(6.75);
        System.out.println("--- Rate revised to Rs.6.75 per unit ---");
        c1.display();
        c2.display();
        c3.display();

        System.out.println("Bill for 100 units (no object): Rs." + Consumer.calculateBill(100));
    }
}
