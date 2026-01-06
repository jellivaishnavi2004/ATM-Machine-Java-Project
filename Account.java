import java.util.ArrayList;
import java.util.List;

public class Account {

    private String accountNumber;
    private int pin;
    private double balance;
    private double dailyLimit = 20000;
    private List<Transaction> transactions = new ArrayList<>();

    public Account(String accountNumber, int pin, double balance) {
        this.accountNumber = accountNumber;
        this.pin = pin;
        this.balance = balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public boolean validatePin(int enteredPin) {
        return this.pin == enteredPin;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        balance += amount;
        transactions.add(new Transaction("DEPOSIT", amount));
    }

    public void withdraw(double amount) throws Exception {
        if (amount > balance)
            throw new Exception("Insufficient Balance");

        if (amount > dailyLimit)
            throw new Exception("Daily limit exceeded");

        balance -= amount;
        dailyLimit -= amount;
        transactions.add(new Transaction("WITHDRAW", amount));
    }

    public void changePin(int newPin) {
        this.pin = newPin;
    }

    public List<Transaction> getTransactions() {
        return transactions;
    }
}
