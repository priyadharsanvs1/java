// Q6. E-Commerce Payment Gateway

abstract class Payment {
    private final String transactionId;        // fixed once generated
    protected final double amount;

    Payment(String transactionId, double amount) {
        this.transactionId = transactionId;
        this.amount = amount;
    }

    String getTransactionId() { return transactionId; }

    // each method processes differently
    abstract void processPayment();

    // common validation procedure (cannot be overridden)
    final boolean validateTransaction() {
        boolean ok = transactionId != null && !transactionId.isEmpty() && amount > 0;
        System.out.println("  Validation of " + transactionId + ": " + (ok ? "PASSED" : "FAILED"));
        return ok;
    }

    // template: validate first, then process
    final void execute() {
        System.out.println(getClass().getSimpleName() + " payment:");
        if (validateTransaction()) {
            processPayment();
        }
    }
}

class CreditCardPayment extends Payment {
    private final String cardLast4;

    CreditCardPayment(String id, double amt, String cardLast4) {
        super(id, amt);
        this.cardLast4 = cardLast4;
    }

    @Override
    void processPayment() {
        System.out.println("  Charged Rs." + amount + " to card ending " + cardLast4 + " after OTP check.");
    }
}

class UpiPayment extends Payment {
    private final String upiId;

    UpiPayment(String id, double amt, String upiId) {
        super(id, amt);
        this.upiId = upiId;
    }

    @Override
    void processPayment() {
        System.out.println("  Collect request of Rs." + amount + " sent to " + upiId + ". Approved.");
    }
}

class NetBankingPayment extends Payment {
    private final String bank;

    NetBankingPayment(String id, double amt, String bank) {
        super(id, amt);
        this.bank = bank;
    }

    @Override
    void processPayment() {
        System.out.println("  Redirected to " + bank + " portal. Rs." + amount + " debited.");
    }
}

public class Q6_PaymentGateway {
    public static void main(String[] args) {
        Payment[] payments = {
            new CreditCardPayment("TXN1001", 2500, "4321"),
            new UpiPayment("TXN1002", 799, "user@upi"),
            new NetBankingPayment("TXN1003", 15000, "SBI"),
            new UpiPayment("TXN1004", -50, "bad@upi")          // fails validation
        };
        for (Payment p : payments) {
            p.execute();
        }
    }
}
