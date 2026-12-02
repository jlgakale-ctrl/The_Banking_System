package model;

public class SavingsAccount extends Account implements InterestPayable {

    private double interestRate = 0.0005;

    public SavingsAccount(String accountNumber, double balance, String branch) {

        super(accountNumber, balance, branch);
    }

    public double calculateMonthlyInterest() {

        return getBalance() * interestRate;
    }

    public void applyMonthlyInterest() {

        double interest = calculateMonthlyInterest();

        addInterest(interest);
    }

    @Override
    public void withdraw(double amount) {

        throw new IllegalArgumentException(
            "Savings accounts do not allow withdrawals"
        );
    }

    @Override
    public String getAccountType() {
        return "Savings Account";
    }
}