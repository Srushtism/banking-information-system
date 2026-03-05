package BankingSystem;


import java.time.LocalDateTime;

public class Transaction {
    private String type;
    private double amount;
    private double balanceAfter;
    private LocalDateTime date;

    public Transaction(String type, double amount, double balanceAfter) {
        this.type = type;
        this.amount = amount;
        this.balanceAfter = balanceAfter;
        this.date = LocalDateTime.now();
    }

    public String toString() {
        return date + " | " + type + " | " + amount + " | Balance: " + balanceAfter;
    }
}

