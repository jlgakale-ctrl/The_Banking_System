package model;

public class InvestmentAccount extends Account implements InterestPayable {

    private double interestRate = 0.05;

    public InvestmentAccount(String accountNumber, double balance, String branch) {

        super(accountNumber, balance, branch);

        if (balance < 500) {
            throw new IllegalArgumentException(
                "Minimum opening deposit is P500"
            );
        }
    }

    public double calculateMonthlyInterest() {

        return getBalance() * interestRate;
    }

    public void applyMonthlyInterest() {

        double interest = calculateMonthlyInterest();

        addInterest(interest);
    }

    @Override
    public String getAccountType() {
        return "Investment Account";
    }
}