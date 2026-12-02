package controllers;

import dao.AccountDAO;
import dao.TransactionDAO;
import javafx.scene.Scene;
import model.Account;
import model.Bank;
import model.Customer;
import model.InterestPayable;
import model.Transaction;
import views.TransactionView;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class TransactionController {
    private final Scene scene;
    private final Bank bank;
    private final Customer customer;
    private final TransactionView view;
    private final AccountDAO accountDAO = new AccountDAO();
    private final TransactionDAO transactionDAO = new TransactionDAO();

    public TransactionController(Scene scene, Bank bank, Customer customer,
                                 AccountController accountController, String accountNumber) {
        this.scene = scene;
        this.bank = bank;
        this.customer = customer;
        this.view = new TransactionView(
            () -> handleDeposit(),
            () -> handleWithdraw(),
            () -> handleInterest(),
            () -> accountController.show()
        );

        List<String> numbers = new ArrayList<>();
        for (Account a : customer.getAccounts()) {
            numbers.add(a.getAccountNumber());
        }
        view.setAccounts(numbers);
        view.setSelectedAccount(accountNumber);
        view.setOnAccountChanged(() -> refresh());
        refresh();
    }

    public void show() {
        scene.setRoot(view);
    }

    private Account currentAccount() {
        String number = view.getSelectedAccount();
        if (number == null) {
            return null;
        }
        return bank.findAccount(customer, number);
    }

    private void refresh() {
        Account a = currentAccount();
        if (a == null) {
            return;
        }
        view.setBalance("BWP " + String.format(Locale.US, "%.2f", a.getBalance()));
        List<String> lines = new ArrayList<>();
        for (Transaction t : a.getTransactions()) {
            lines.add(t.toString());
        }
        view.setHistory(lines);
    }

    private double readAmount() {
        try {
            return Double.parseDouble(view.getAmount().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    // saves any new transactions and the new balance to the database
    private void persist(Account a, int sizeBefore) {
        List<Transaction> all = a.getTransactions();
        for (int i = sizeBefore; i < all.size(); i++) {
            transactionDAO.insert(a.getAccountNumber(), all.get(i));
        }
        accountDAO.updateBalance(a);
    }

    private void handleDeposit() {
        Account a = currentAccount();
        if (a == null) {
            view.setMessage("Select an account first");
            return;
        }
        double amount = readAmount();
        if (amount <= 0) {
            view.setMessage("Enter a valid amount");
            return;
        }
        try {
            int before = a.getTransactions().size();
            a.deposit(amount);
            persist(a, before);
            view.clearAmount();
            view.setMessage("Deposit successful");
            refresh();
        } catch (RuntimeException e) {
            view.setMessage(e.getMessage());
        }
    }

    private void handleWithdraw() {
        Account a = currentAccount();
        if (a == null) {
            view.setMessage("Select an account first");
            return;
        }
        double amount = readAmount();
        if (amount <= 0) {
            view.setMessage("Enter a valid amount");
            return;
        }
        try {
            int before = a.getTransactions().size();
            a.withdraw(amount);
            persist(a, before);
            view.clearAmount();
            view.setMessage("Withdrawal successful");
            refresh();
        } catch (RuntimeException e) {
            view.setMessage(e.getMessage());
        }
    }

    private void handleInterest() {
        Account a = currentAccount();
        if (a == null) {
            view.setMessage("Select an account first");
            return;
        }
        if (a instanceof InterestPayable) {
            try {
                InterestPayable ip = (InterestPayable) a;
                double interest = ip.calculateMonthlyInterest();
                int before = a.getTransactions().size();
                ip.applyMonthlyInterest();
                persist(a, before);
                view.setMessage("Interest paid: BWP " + String.format(Locale.US, "%.2f", interest));
                refresh();
            } catch (RuntimeException e) {
                view.setMessage(e.getMessage());
            }
        } else {
            view.setMessage("Cheque accounts do not earn interest");
        }
    }
}