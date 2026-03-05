package BankingSystem;
import java.util.ArrayList;
import java.util.List;

public class Account {
    private int accountNumber;
    private User user;
    private double balance;
    private List<Transaction> transactions;

    public Account(int accountNumber, User user, double balance) {
        this.accountNumber = accountNumber;
        this.user = user;
        this.balance = balance;
        this.transactions = new ArrayList<>();
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public User getUser() {
        return user;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        balance += amount;
        transactions.add(new Transaction("Deposit", amount, balance));
    }

    public void withdraw(double amount) throws InsufficientFundsException {
        if (amount > balance) {
            throw new InsufficientFundsException("Insufficient Balance!");
        }
        balance -= amount;
        transactions.add(new Transaction("Withdraw", amount, balance));
    }

    public List<Transaction> getTransactions() {
        return transactions;
    }
    public void addTransaction(String type, double amount) {
        transactions.add(new Transaction(type, amount, balance));
    }
    public void deductBalanceOnly(double amount) throws InsufficientFundsException {
        if (amount > balance) {
            throw new InsufficientFundsException("Insufficient Balance!");
        }
        balance -= amount;
    }

    public void addBalanceOnly(double amount) {
        balance += amount;
    }
}