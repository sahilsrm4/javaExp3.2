
import java.util.*;

class Account {
    private int accNo;
    private String holderName;
    private double balance;

    public Account(int accNo, String holderName, double balance) {
        this.accNo = accNo;
        this.holderName = holderName;
        this.balance = balance;
    }

    public int getAccNo() { return accNo; }
    public double getBalance() { return balance; }

    public void deposit(double amt) { balance += amt; }
    public void withdraw(double amt) { balance -= amt; }

    @Override
    public String toString() {
        return "Account [AccNo=" + accNo + ", Holder=" + holderName + ", Balance=" + balance + "]";
    }
}

class BankService {
    private Map<Integer, Account> accounts = new HashMap<>();

    public void addAccount(Account acc) {
        accounts.put(acc.getAccNo(), acc);
    }

    public void transferMoney(int fromAcc, int toAcc, double amount) {
        Account sender = accounts.get(fromAcc);
        Account receiver = accounts.get(toAcc);

        System.out.println("\n--- Transaction Started ---");
        try {
            if (sender == null || receiver == null)
                throw new Exception("Invalid Account!");

            if (sender.getBalance() < amount)
                throw new Exception("Insufficient Balance!");

            sender.withdraw(amount);
            receiver.deposit(amount);

            System.out.println("Transfer successful: ₹" + amount + " from " + fromAcc + " to " + toAcc);
            System.out.println("--- Transaction Committed ---");
        } catch (Exception e) {
            System.out.println("Transaction Failed: " + e.getMessage());
            System.out.println("--- Transaction Rolled Back ---");
        }
    }

    public void showAllAccounts() {
        accounts.values().forEach(System.out::println);
    }
}

public class PartC_Transaction {
    public void runTransactionExample() {
        System.out.println("\n=== Part (c): Transaction Management Simulation ===");

        BankService bank = new BankService();
        bank.addAccount(new Account(101, "John", 5000));
        bank.addAccount(new Account(102, "Emma", 3000));
        bank.showAllAccounts();

        bank.transferMoney(101, 102, 2000);
        bank.transferMoney(102, 101, 6000); // should fail and rollback

        bank.showAllAccounts();
    }
}
