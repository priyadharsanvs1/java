// Q10. Product Inventory Management System

class Product {
    private static double taxPercent;

    // static block: initialised to 18% when class is first loaded
    static {
        taxPercent = 18.0;
        System.out.println("[Inventory loaded] Tax set to " + taxPercent + "%");
    }

    private final int productId;
    private final String name;
    private final double price;

    Product(int productId, String name, double price) {
        this.productId = productId;
        this.name = name;
        this.price = price;
    }

    static void setTaxPercent(double t) {
        taxPercent = t;
    }

    // static: final price for any price value, no Product object needed
    static double calculateFinalPrice(double price) {
        return price + (price * taxPercent / 100);
    }

    void display() {
        System.out.println("ID: " + productId + " | " + name + " | Price: " + price
                + " | Final price (tax " + taxPercent + "%): " + calculateFinalPrice(price));
    }
}

public class Q10_ProductInventory {
    public static void main(String[] args) {
        Product p1 = new Product(1, "Keyboard", 1000);
        Product p2 = new Product(2, "Mouse", 500);
        Product p3 = new Product(3, "Monitor", 8000);

        System.out.println("--- Before revision ---");
        p1.display();
        p2.display();
        p3.display();

        Product.setTaxPercent(12.0);
        System.out.println("--- After revision ---");
        p1.display();
        p2.display();
        p3.display();

        System.out.println("Final price of 2500 (no object): " + Product.calculateFinalPrice(2500));
    }
}
