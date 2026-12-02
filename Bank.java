package model;

import java.util.ArrayList;
import java.util.List;

public class Bank {

    private String bankName;
    private String branch;
    private List<Customer> customers;
    private int nextAccountNumber = 1001;

    public Bank(String bankName, String branch) {
        this.bankName = bankName;
        this.branch = branch;
        customers = new ArrayList<Customer>();
    }

    public void registerCustomer(Customer customer) {
        if (customer == null) {
            throw new IllegalArgumentException("Customer cannot be null");
        }

        customers.add(customer);
    }

    // your original method: opens an account you already built
    public void openAccount(Customer customer, Account account) {
        if (!customers.contains(customer)) {
            throw new IllegalArgumentException("Customer is not registered");
        }

        customer.openAccount(account);
    }

    // overloaded: builds the right account from what was typed on the screen
    public Account openAccount(Customer customer, String type, String branch,
            double initialDeposit, String employerName,
            String employerAddress) {

        String number = "ACC-" + nextAccountNumber;
        Account account;

        if (type.equals("Savings Account")) {
            account = new SavingsAccount(number, initialDeposit, branch);
        } else if (type.equals("Investment Account")) {
            account = new InvestmentAccount(number, initialDeposit, branch);
        } else if (type.equals("Cheque Account")) {
            account = new ChequeAccount(number, initialDeposit, branch,
                                        employerName, employerAddress);
        } else {
            throw new IllegalArgumentException("Unknown account type");
        }

        openAccount(customer, account);
        nextAccountNumber++;
        return account;
    }

    // returns the customer if the login is correct, otherwise null
    public Customer login(String username, String password) {
        for (Customer c : customers) {
            if (c.getUsername().equals(username) && c.checkPassword(password)) {
                return c;
            }
        }
        return null;
    }

    public Account findAccount(Customer customer, String accountNumber) {
        for (Account a : customer.getAccounts()) {
            if (a.getAccountNumber().equals(accountNumber)) {
                return a;
            }
        }
        return null;
    }

    public void processMonthlyInterest() {
        for (Customer customer : customers) {
            for (Account account : customer.getAccounts()) {
                if (account instanceof InterestPayable) {
                    InterestPayable interest = (InterestPayable) account;
                    interest.applyMonthlyInterest();
                }
            }
        }
    }

    public String getBankName() {
        return bankName;
    }

    public String getBranch() {
        return branch;
    }

    public List<Customer> getCustomers() {
        return customers;
    }
        public void setNextAccountNumber(int next) {
        this.nextAccountNumber = next;
    }
}