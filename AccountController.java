package controllers;

import dao.AccountDAO;
import javafx.scene.Scene;
import model.Account;
import model.Bank;
import model.Customer;
import views.AccountView;

import java.util.ArrayList;
import java.util.List;

public class AccountController {
    private final Scene scene;
    private final Bank bank;
    private final Customer customer;
    private final AccountView view;
    private final AccountDAO accountDAO = new AccountDAO();

    public AccountController(Scene scene, Bank bank, Customer customer) {
        this.scene = scene;
        this.bank = bank;
        this.customer = customer;
        this.view = new AccountView(
            () -> handleViewTransactions(),
            () -> handleOpenAccount(),
            () -> new LoginController(scene, bank).show()
        );
        view.setCustomerName(customer.getFullName());
        refreshAccounts();
    }

    public void show() {
        refreshAccounts();
        scene.setRoot(view);
    }

    private void refreshAccounts() {
        List<String> lines = new ArrayList<>();
        for (Account a : customer.getAccounts()) {
            lines.add(a.toString());
        }
        view.setAccounts(lines);
    }

    private void handleViewTransactions() {
        String number = view.getSelectedAccountNumber();
        if (number == null) {
            view.setMessage("Choose an account first");
            return;
        }
        new TransactionController(scene, bank, customer, this, number).show();
    }

    private void handleOpenAccount() {
        String type = view.getAccountType();
        String branch = view.getBranch().trim();

        if (type == null) {
            view.setMessage("Select an account type");
            return;
        }
        if (branch.isEmpty()) {
            view.setMessage("Enter a branch");
            return;
        }

        double deposit;
        try {
            deposit = Double.parseDouble(view.getInitialDeposit().trim());
        } catch (NumberFormatException e) {
            view.setMessage("Enter a valid initial deposit");
            return;
        }
        if (deposit < 0) {
            view.setMessage("Initial deposit cannot be negative");
            return;
        }

        try {
            Account account = bank.openAccount(customer, type, branch, deposit,
                    view.getCompanyName().trim(), view.getCompanyAddress().trim());
            accountDAO.insert(account, customer.getCustomerId());   // save to the database
            refreshAccounts();
            view.clearForm();
            view.setMessage("Account " + account.getAccountNumber() + " opened!");
        } catch (RuntimeException e) {
            view.setMessage(e.getMessage());
        }
    }
}