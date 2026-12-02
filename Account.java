package model;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public abstract class Account {

    private String accountNumber;
    private double balance;
    private String branch;
    private List<Transaction> transactions;

    private static int transactionCounter = 1;

    public Account(String accountNumber, double balance, String branch) {

        if (accountNumber == null || accountNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Account number is required");
        }

        if (balance < 0) {
            throw new IllegalArgumentException("Balance cannot be negative");
        }

        this.accountNumber = accountNumber;
        this.balance = balance;
        this.branch = branch;
        transactions = new ArrayList<Transaction>();

        if (balance > 0) {
            transactions.add(new Transaction(
                transactionCounter++, "Deposit", balance, "Opening deposit"
            ));
        }
    }

    public void deposit(double amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException("Enter a valid amount");
        }

        balance = balance + amount;

        Transaction transaction = new Transaction(
            transactionCounter++, "Deposit", amount, "Money deposited"
        );

        transactions.add(transaction);
    }

    public void withdraw(double amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException("Enter a valid amount");
        }

        if (amount > balance) {
            throw new IllegalArgumentException("Insufficient balance");
        }

        balance = balance - amount;

        Transaction transaction = new Transaction(
            transactionCounter++, "Withdrawal", amount, "Money withdrawn"
        );

        transactions.add(transaction);
    }

    protected void addInterest(double amount) {

        if (amount > 0) {

            balance = balance + amount;

            Transaction transaction = new Transaction(
                transactionCounter++, "Interest", amount,
                "Monthly interest added"
            );

            transactions.add(transaction);
        }
    }

    // each account type says what it is called
    public abstract String getAccountType();

    public String getAccountDetails() {

        return "Account Number: " + accountNumber +
               "\nBalance: P" + balance +
               "\nBranch: " + branch;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public String getBranch() {
        return branch;
    }

    public List<Transaction> getTransactions() {
        return transactions;
    }

    // used by the account list on the screen: ACC-1001 - Savings Account - BWP 1200.00
    @Override
    public String toString() {
        return accountNumber + " - " + getAccountType() + " - BWP "
               + String.format(Locale.US, "%.2f", balance);
    }
        // loads a saved account from the database
    public void restore(double balance, List<Transaction> history) {
        this.balance = balance;
        this.transactions.clear();
        this.transactions.addAll(history);
    }
} 
