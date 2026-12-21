import java.io.FileNotFoundException;
import java.io.IOException;

// Q2. Bank withdrawal - valid vs invalid overriding

class BankAccount {
    protected int accountNumber;
    protected double balance;

    BankAccount(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    protected double withdraw(double amount) throws IOException {
        if (amount <= balance) {
            balance -= amount;
        } else {
            System.out.println("  Rejected: insufficient balance.");
        }
        return balance;
    }
}

class SavingsAccount extends BankAccount {
    private static final double MIN_BALANCE = 5000;

    SavingsAccount(int no, double bal) { super(no, bal); }

    // VALID: same return type, same params, SAME access, no exception
    @Override
    protected double withdraw(double amount) {
        if (balance - amount >= MIN_BALANCE) {
            balance -= amount;
        } else {
            System.out.println("  Rejected: minimum balance Rs.5000 must be maintained.");
        }
        return balance;
    }
}

class CurrentAccount extends BankAccount {
    private static final double OVERDRAFT_LIMIT = 50000;

    CurrentAccount(int no, double bal) { super(no, bal); }

    // VALID: access WIDENED (protected -> public)
    //        exception NARROWED (IOException -> FileNotFoundException)
    @Override
    public double withdraw(double amount) throws FileNotFoundException {
        if (balance - amount >= -OVERDRAFT_LIMIT) {
            balance -= amount;
        } else {
            System.out.println("  Rejected: overdraft limit Rs.50000 exceeded.");
        }
        return balance;
    }
}

class SeniorCitizenAccount extends BankAccount {
    private static final double MIN_BALANCE = 5000;
    private static final double SENIOR_BENEFIT = 2000;   // extra withdrawable amount

    SeniorCitizenAccount(int no, double bal) { super(no, bal); }

    // VALID override. Minimum balance is effectively reduced by the Rs.2000 benefit.
    @Override
    protected double withdraw(double amount) {
        if (balance - amount >= MIN_BALANCE - SENIOR_BENEFIT) {
            balance -= amount;
        } else {
            System.out.println("  Rejected: limit exceeded (min balance Rs.3000 for seniors).");
        }
        return balance;
    }

    // VALID but NOT an override: different parameter type -> OVERLOADING
    public double withdraw(int amount) {
        System.out.println("  (overloaded withdraw(int) called)");
        return withdraw((double) amount);
    }
}

public class Q2_BankWithdraw {
    public static void main(String[] args) throws IOException {
        BankAccount a;                                     // common base reference

        System.out.println("Savings (balance 20000, withdraw 14000):");
        a = new SavingsAccount(1, 20000);
        System.out.println("  Remaining: " + a.withdraw(14000));    // would leave 6000 -> ok

        System.out.println("Savings (balance 20000, withdraw 16000):");
        a = new SavingsAccount(2, 20000);
        System.out.println("  Remaining: " + a.withdraw(16000));    // would leave 4000 -> rejected

        System.out.println("Current (balance 10000, withdraw 55000):");
        a = new CurrentAccount(3, 10000);
        System.out.println("  Remaining: " + a.withdraw(55000));    // -45000 -> ok

        System.out.println("Current (balance 10000, withdraw 70000):");
        a = new CurrentAccount(4, 10000);
        System.out.println("  Remaining: " + a.withdraw(70000));    // -60000 -> rejected

        System.out.println("Senior (balance 6000, withdraw 2500):");
        a = new SeniorCitizenAccount(5, 6000);
        System.out.println("  Remaining: " + a.withdraw(2500));     // 3500 >= 3000 -> ok

        System.out.println("Senior (balance 6000, withdraw 3500):");
        a = new SeniorCitizenAccount(6, 6000);
        System.out.println("  Remaining: " + a.withdraw(3500));     // 2500 < 3000 -> rejected

        System.out.println("Overloading demo:");
        SeniorCitizenAccount s = new SeniorCitizenAccount(7, 9000);
        System.out.println("  Remaining: " + s.withdraw(1000));     // int -> overloaded version
    }
}

/* ---------------------------------------------------------------
   Analysis of the other developer's changes

   1. Base returns double, derived returns int
      -> INVALID. Primitive return types must be identical.
         Error: "return type int is not compatible with double".
         (Only reference types may use a covariant return, e.g. Object -> String.)

   2. Base throws IOException, derived throws Exception
      -> INVALID. An overriding method cannot throw a broader checked exception.
         Allowed: same exception, a subclass (FileNotFoundException - used in
         CurrentAccount), or no exception at all (SavingsAccount).

   3. Base protected, derived public
      -> VALID. Access can be widened (CurrentAccount).

   4. Base accepts double, derived accepts int
      -> NOT overriding. The signature differs, so it is OVERLOADING. The code
         compiles, but calling through a BankAccount reference still runs the
         base-class withdraw(double). @Override on it would give a compile error.
   --------------------------------------------------------------- */
