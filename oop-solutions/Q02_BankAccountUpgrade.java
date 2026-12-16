/**
 * Q2. Bank Account Upgrade
 * Demonstrates inheritance, copy constructors for duplicating an existing account,
 * overridden withdrawal validation against a minimum balance, and crediting interest.
 */
public class Q02_BankAccountUpgrade {

    static class BankAccount {
        private final String accountNumber;
        private final String holderName;
        protected double balance;

        public BankAccount(String accountNumber, String holderName, double balance) {
            if (balance < 0) {
                throw new IllegalArgumentException("Initial balance cannot be negative");
            }
            this.accountNumber = accountNumber;
            this.holderName = holderName;
            this.balance = balance;
        }

        // Copy constructor
        public BankAccount(BankAccount other) {
            this(other.accountNumber, other.holderName, other.balance);
        }

        public String getAccountNumber() {
            return accountNumber;
        }

        public String getHolderName() {
            return holderName;
        }

        public double getBalance() {
            return balance;
        }

        public void deposit(double amount) {
            if (amount <= 0) {
                throw new IllegalArgumentException("Deposit amount must be positive");
            }
            balance += amount;
        }

        public boolean withdraw(double amount) {
            if (amount <= 0 || amount > balance) {
                System.out.printf("Withdrawal of %.2f rejected (insufficient funds).%n", amount);
                return false;
            }
            balance -= amount;
            System.out.printf("Withdrew %.2f. New balance: %.2f%n", amount, balance);
            return true;
        }

        public void display() {
            System.out.printf("Account[%s] | Holder: %s | Balance: %.2f%n",
                    accountNumber, holderName, balance);
        }
    }

    static class SavingsAccount extends BankAccount {
        private final double interestRate; // annual percentage rate, e.g., 4.5
        private final double minimumBalance;

        public SavingsAccount(String accountNumber, String holderName, double balance,
                              double interestRate, double minimumBalance) {
            super(accountNumber, holderName, balance);
            if (balance < minimumBalance) {
                throw new IllegalArgumentException("Initial balance cannot be below minimum balance");
            }
            this.interestRate = interestRate;
            this.minimumBalance = minimumBalance;
        }

        // Copy constructor: exact duplicate of an existing SavingsAccount
        public SavingsAccount(SavingsAccount other) {
            super(other);
            this.interestRate = other.interestRate;
            this.minimumBalance = other.minimumBalance;
        }

        // Upgrade constructor: create a SavingsAccount duplicating an existing BankAccount's details
        public SavingsAccount(BankAccount existingAccount, double interestRate, double minimumBalance) {
            super(existingAccount);
            if (getBalance() < minimumBalance) {
                throw new IllegalArgumentException("Existing balance is below required minimum balance");
            }
            this.interestRate = interestRate;
            this.minimumBalance = minimumBalance;
        }

        @Override
        public boolean withdraw(double amount) {
            if (amount <= 0) {
                System.out.println("Withdrawal rejected: amount must be positive.");
                return false;
            }
            if (balance - amount < minimumBalance) {
                System.out.printf("Withdrawal of %.2f REJECTED: balance %.2f would drop below minimum %.2f.%n",
                        amount, balance - amount, minimumBalance);
                return false;
            }
            balance -= amount;
            System.out.printf("Withdrawal of %.2f SUCCEEDED. Remaining balance: %.2f%n",
                    amount, balance);
            return true;
        }

        public double creditInterest() {
            double interest = balance * (interestRate / 100.0);
            balance += interest;
            System.out.printf("Credited %.2f%% interest (%.2f). New balance: %.2f%n",
                    interestRate, interest, balance);
            return interest;
        }

        @Override
        public void display() {
            super.display();
            System.out.printf("  Savings Details -> Interest Rate: %.2f%% | Minimum Balance: %.2f%n",
                    interestRate, minimumBalance);
        }
    }

    public static void main(String[] args) {
        SavingsAccount original = new SavingsAccount("SB-1001", "Priya Nair", 5000.0, 5.0, 1000.0);
        System.out.println("=== Original Savings Account ===");
        original.display();

        System.out.println("\n=== Exact Duplicate Opened via Copy Constructor ===");
        SavingsAccount duplicate = new SavingsAccount(original);
        duplicate.display();

        System.out.println("\n=== Testing Withdrawals on Duplicate Account ===");
        boolean ok = duplicate.withdraw(3500.0);      // leaves 1500.0 >= 1000.0 -> succeeds
        boolean rejected = duplicate.withdraw(800.0); // would leave 700.0 < 1000.0 -> rejected

        System.out.println("\n=== Crediting Interest ===");
        duplicate.creditInterest();

        System.out.println("\n=== Final State Comparison (Original Unchanged) ===");
        original.display();
        duplicate.display();

        assert ok;
        assert !rejected;
        assert Math.abs(duplicate.getBalance() - 1575.0) < 1e-6;
        assert Math.abs(original.getBalance() - 5000.0) < 1e-6;
    }
}
