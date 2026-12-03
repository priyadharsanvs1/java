import java.util.ArrayList;
import java.util.List;

class Account {
    private final String accountNo;
    private final String holder;
    private double balance;
    private final List<String> logs = new ArrayList<>();

    Account(String accountNo, String holder, double balance) {
        this.accountNo = accountNo;
        this.holder = holder;
        this.balance = balance;
    }

    void transfer(double amount, Account to) {
        transfer(amount, to, "Standard transfer", false);
    }

    void transfer(double amount, Account to, String remark) {
        transfer(amount, to, remark, false);
    }

    void transfer(double amount, Account to, boolean notifyBySms) {
        transfer(amount, to, "Standard transfer", notifyBySms);
    }

    void transfer(Account to, double amount) {
        transfer(amount, to, "Standard transfer", false);
    }

    private void transfer(double amount, Account to, String remark, boolean notifyBySms) {
        if (to == null || to == this) {
            throw new IllegalArgumentException("Invalid target account");
        }
        if (amount <= 0) {
            throw new IllegalArgumentException("Transfer amount must be positive");
        }
        if (amount > balance) {
            String failMsg = String.format("FAILED transfer of %.2f to %s (insufficient funds: %.2f)",
                    amount, to.accountNo, balance);
            logs.add(failMsg);
            System.out.println("[" + accountNo + "] " + failMsg);
            return;
        }

        balance -= amount;
        to.balance += amount;

        String smsNote = notifyBySms ? " [SMS sent]" : "";
        String sentLog = String.format("Sent %.2f to %s (%s)%s", amount, to.accountNo, remark, smsNote);
        String recvLog = String.format("Received %.2f from %s (%s)", amount, accountNo, remark);
        logs.add(sentLog);
        to.logs.add(recvLog);

        System.out.println("[" + accountNo + "] " + sentLog);
    }

    void printSummary() {
        System.out.printf("%s (%s) balance: %.2f | logs: %s%n", accountNo, holder, balance, logs);
    }
}

/*
 * Why transfer(100, acc) and transfer(acc, 100) behave differently & why it's bad API design:
 * Both calls end up invoking the same underlying logic here, only because transfer(Account, double)
 * swaps the arguments before delegating. At compile time, Java picks transfer(double, Account)
 * for transfer(100, acc) and transfer(Account, double) for transfer(acc, 100) purely from
 * parameter order. Having two overloads that take the exact same information in reversed order
 * is poor API design: callers constantly second-guess whether the amount comes first or second,
 * code reviews become harder, and it breaks the consistency of the other overloads where amount
 * is always the first parameter.
 */
public class Q13_BankingTransactions {
    public static void main(String[] args) {
        Account a1 = new Account("ACC-101", "Ananya", 5000.0);
        Account a2 = new Account("ACC-102", "Karan", 1200.0);

        a1.transfer(100, a2);
        a1.transfer(500, a2, "Rent split");
        a1.transfer(250, a2, true);
        a2.transfer(a1, 100);
        a2.transfer(9999, a1); // should fail balance check

        System.out.println();
        a1.printSummary();
        a2.printSummary();
    }
}
