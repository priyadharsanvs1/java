// Q5. Online Shopping Cart System

class Customer {
    private static int totalProducts = 0;     // across all customers

    private final String name;
    private int cartCount = 0;                // this customer's cart

    Customer(String name) {
        this.name = name;
    }

    void addProduct(int quantity) {
        cartCount += quantity;
        totalProducts += quantity;            // update overall count
    }

    static int getTotalProducts() {
        return totalProducts;
    }

    void display() {
        System.out.println("Customer: " + name + " | Products in cart: " + cartCount);
    }
}

public class Q5_ShoppingCart {
    public static void main(String[] args) {
        Customer c1 = new Customer("Priya");
        Customer c2 = new Customer("Ravi");
        Customer c3 = new Customer("Sana");

        c1.addProduct(3);
        c2.addProduct(5);
        c3.addProduct(2);
        c1.addProduct(4);

        c1.display();
        c2.display();
        c3.display();
        System.out.println("Total products added by all customers: " + Customer.getTotalProducts());
    }
}
