// Q2. Bank Account Management System

class SavingsAccount {
    private static double interestRate = 6.0;     // common rate (%) for all accounts

    private final int accountNumber;
    private double balance;

    SavingsAccount(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    static void setInterestRate(double newRate) {
        interestRate = newRate;
    }

    static double getInterestRate() {
        return interestRate;
    }

    // static: interest for a given account, no extra account object needed
    static double calculateInterest(SavingsAccount acc) {
        return acc.balance * interestRate / 100;
    }

    void display() {
        System.out.println("Acc No: " + accountNumber + " | Balance: " + balance
                + " | Interest @" + interestRate + "% = " + calculateInterest(this));
    }
}

public class Q2_BankAccount {
    public static void main(String[] args) {
        SavingsAccount a1 = new SavingsAccount(1001, 10000);
        SavingsAccount a2 = new SavingsAccount(1002, 25000);

        System.out.println("--- Rate = " + SavingsAccount.getInterestRate() + "% ---");
        a1.display();
        a2.display();

        SavingsAccount.setInterestRate(7.5);       // bank revises the rate
        SavingsAccount a3 = new SavingsAccount(1003, 50000);   // new account after revision

        System.out.println("--- Rate revised to " + SavingsAccount.getInterestRate() + "% ---");
        a1.display();
        a2.display();
        a3.display();
    }
}
