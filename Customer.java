package model;

import java.util.ArrayList;
import java.util.List;

public class Customer {

    private int customerId;
    private String firstName;
    private String surname;
    private String phoneNumber;
    private String email;
    private String username;
    private String password;
    private List<Account> accounts;

    // original constructor
    public Customer(int customerId, String firstName, String surname,
                    String phoneNumber, String email) {
        this(customerId, firstName, surname, phoneNumber, email, "", "");
    }

    // new constructor with login details
    public Customer(int customerId, String firstName, String surname,
                    String phoneNumber, String email,
                    String username, String password) {

        this.customerId = customerId;
        this.firstName = firstName;
        this.surname = surname;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.username = username;
        this.password = password;

        accounts = new ArrayList<Account>();
    }

    public void openAccount(Account account) {
        if (account == null) {
            throw new IllegalArgumentException("Account cannot be null");
        }

        accounts.add(account);
    }

    public boolean checkPassword(String attempt) {
        return password != null && !password.isEmpty() && password.equals(attempt);
    }

    public String getCustomerDetails() {
        return "Customer ID: " + customerId +
               "\nFirst Name: " + firstName +
               "\nSurname: " + surname +
               "\nPhone Number: " + phoneNumber +
               "\nEmail: " + email;
    }

    public String getFullName() {
        return firstName + " " + surname;
    }

    public List<Account> getAccounts() {
        return accounts;
    }

    public int getCustomerId() {
        return customerId;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getSurname() {
        return surname;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getEmail() {
        return email;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }
}