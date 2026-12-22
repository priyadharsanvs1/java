// Q2. Secure Banking System

abstract class Account {
    protected static final double MIN_BALANCE = 1000;   // fixed, cannot be modified

    private final long accountNumber;                    // never changes
    protected double balance;

    Account(long accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    // common operations
    void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("  Invalid deposit amount.");
            return;
        }
        balance += amount;
        System.out.println("  Deposited Rs." + amount);
    }

    final void displayBalance() {
        System.out.println("  Account " + accountNumber + " balance: Rs." + balance);
    }

    // account-specific rule
    abstract void withdraw(double amount);
}

class SavingsAccount extends Account {
    SavingsAccount(long no, double bal) { super(no, bal); }

    @Override
    void withdraw(double amount) {
        if (balance - amount >= MIN_BALANCE) {
            balance -= amount;
            System.out.println("  Withdrawn Rs." + amount);
        } else {
            System.out.println("  Denied: must keep minimum balance Rs." + MIN_BALANCE);
        }
    }
}

class CurrentAccount extends Account {
    private static final double OVERDRAFT = 20000;

    CurrentAccount(long no, double bal) { super(no, bal); }

    @Override
    void withdraw(double amount) {
        if (balance - amount >= -OVERDRAFT) {
            balance -= amount;
            System.out.println("  Withdrawn Rs." + amount + " (overdraft allowed up to Rs." + OVERDRAFT + ")");
        } else {
            System.out.println("  Denied: overdraft limit exceeded.");
        }
    }
}

public class Q2_SecureBanking {
    public static void main(String[] args) {
        Account s = new SavingsAccount(5001, 8000);
        Account c = new CurrentAccount(6001, 5000);

        System.out.println("Savings:");
        s.deposit(2000);
        s.withdraw(9500);          // leaves 500 -> denied
        s.withdraw(5000);          // OK
        s.displayBalance();

        System.out.println("Current:");
        c.deposit(1000);
        c.withdraw(20000);         // balance goes negative within overdraft
        c.withdraw(10000);         // beyond overdraft -> denied
        c.displayBalance();
    }
}
