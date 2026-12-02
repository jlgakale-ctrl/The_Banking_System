package model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class Transaction {

    private int transactionId;
    private String transactionType;
    private double amount;
    private LocalDateTime transactionDate;
    private String description;

    public Transaction(int transactionId, String transactionType,
                       double amount, String description) {

        this.transactionId = transactionId;
        this.transactionType = transactionType;
        this.amount = amount;
        this.description = description;
        this.transactionDate = LocalDateTime.now();
    }

    // used when loading a saved transaction from the database
    public Transaction(int transactionId, String transactionType, double amount,
                       String description, LocalDateTime transactionDate) {

        this.transactionId = transactionId;
        this.transactionType = transactionType;
        this.amount = amount;
        this.description = description;
        this.transactionDate = transactionDate;
    }

    public int getTransactionId() {
        return transactionId;
    }

    public String getTransactionType() {
        return transactionType;
    }

    public double getAmount() {
        return amount;
    }

    public LocalDateTime getTransactionDate() {
        return transactionDate;
    }

    public String getDescription() {
        return description;
    }

    public String getTransactionDetails() {
        return transactionId + " | " + transactionType +
               " | P" + amount + " | " + transactionDate +
               " | " + description;
    }

    // used by the transaction history list on the screen
    @Override
    public String toString() {
        return transactionDate.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"))
               + " | " + transactionType
               + " | " + String.format(Locale.US, "%.2f", amount)
               + " | " + description;
    }
}