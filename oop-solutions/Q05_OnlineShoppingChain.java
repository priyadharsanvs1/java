/**
 * Q5. Online Shopping Product Chain
 * Multilevel pricing override: Product -> ElectronicProduct -> Smartphone.
 *
 * EXPLANATION (in comments) of how each level contributes to finalPrice():
 * 1. Product.finalPrice() provides the base catalog price (e.g., 50,000.00).
 * 2. ElectronicProduct.finalPrice() calls super.finalPrice() to retrieve the base
 *    price and adds 18% GST (`base * 1.18`), representing tax on electronics.
 * 3. Smartphone.finalPrice() calls super.finalPrice() to get the GST-inclusive
 *    electronic price and subtracts the flat exchange discount (clamped at >= 0),
 *    yielding the customer's payable price.
 */
public class Q05_OnlineShoppingChain {

    static class Product {
        private final String id;
        private final String name;
        private final double price;

        public Product(String id, String name, double price) {
            this.id = id;
            this.name = name;
            this.price = price;
        }

        public double finalPrice() {
            return price;
        }

        public void display() {
            System.out.printf("Product[%s] %s | Base Price: %.2f%n", id, name, price);
        }
    }

    static class ElectronicProduct extends Product {
        private final int warrantyMonths;
        private final String brand;

        public ElectronicProduct(String id, String name, double price,
                                 int warrantyMonths, String brand) {
            super(id, name, price);
            this.warrantyMonths = warrantyMonths;
            this.brand = brand;
        }

        @Override
        public double finalPrice() {
            // Adds 18% GST on top of Product's base price
            return super.finalPrice() * 1.18;
        }

        @Override
        public void display() {
            super.display();
            System.out.printf("  Brand: %s | Warranty: %d months | With 18%% GST: %.2f%n",
                    brand, warrantyMonths, super.finalPrice() * 1.18);
        }
    }

    static class Smartphone extends ElectronicProduct {
        private final int ramGB;
        private final int storageGB;
        private final int batteryMah;
        private final double exchangeDiscount;

        public Smartphone(String id, String name, double price,
                          int warrantyMonths, String brand,
                          int ramGB, int storageGB, int batteryMah,
                          double exchangeDiscount) {
            super(id, name, price, warrantyMonths, brand);
            this.ramGB = ramGB;
            this.storageGB = storageGB;
            this.batteryMah = batteryMah;
            this.exchangeDiscount = exchangeDiscount;
        }

        @Override
        public double finalPrice() {
            // Applies flat exchange discount on top of GST-inclusive price
            return Math.max(0.0, super.finalPrice() - exchangeDiscount);
        }

        @Override
        public void display() {
            super.display();
            System.out.printf("  Specs: %dGB RAM / %dGB Storage / %dmAh | Exchange Discount: -%.2f | Final Price: %.2f%n",
                    ramGB, storageGB, batteryMah, exchangeDiscount, finalPrice());
        }
    }

    public static void main(String[] args) {
        Smartphone phone = new Smartphone(
                "P-900", "Pixel Pro", 50000.0,
                12, "Google",
                12, 256, 5000,
                8000.0
        );

        phone.display();
        System.out.printf("%nPayable Final Price: %.2f%n", phone.finalPrice());

        // 50000 * 1.18 = 59000; 59000 - 8000 = 51000
        assert Math.abs(phone.finalPrice() - 51000.0) < 1e-6;
    }
}
