import controllers.LoginController;
import dao.AccountDAO;
import dao.CustomerDAO;
import dao.DatabaseManager;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import model.Account;
import model.Bank;
import model.Customer;

public class Main extends Application {

    @Override
    public void start(Stage stage) {

        // 1. connect to the database and create the tables if needed
        DatabaseManager.initialise();
        CustomerDAO customerDAO = new CustomerDAO();
        AccountDAO accountDAO = new AccountDAO();

        // 2. fill the bank either with sample data (first run) or saved data
        Bank bank = new Bank("Botswana Demo Bank", "Gaborone");
        if (customerDAO.count() == 0) {
            loadSampleData(bank);
            saveToDatabase(bank, customerDAO, accountDAO);
        } else {
            loadFromDatabase(bank, customerDAO, accountDAO);
        }

        // 3. show the login screen
        Scene scene = new Scene(new Pane(), 650, 750);
        new LoginController(scene, bank).show();

        stage.setScene(scene);
        stage.setTitle("Banking System");
        stage.show();
    }

    // creates 10 customers, each with at least one account
    private void loadSampleData(Bank bank) {

        // first name, surname, phone, email, username, password, town
        String[][] people = {
            {"Jaden",     "Smith",   "71000001", "jaden@email.com",     "admin",     "1234",    "Gaborone"},
            {"Neo",       "Kgosi",   "71000002", "neo@email.com",       "neo",       "pass123", "Maun"},
            {"Kabelo",    "Moyo",    "71000003", "kabelo@email.com",    "kabelo",    "pass123", "Francistown"},
            {"Thato",     "Molefe",  "71000004", "thato@email.com",     "thato",     "pass123", "Gaborone"},
            {"Lerato",    "Dube",    "71000005", "lerato@email.com",    "lerato",    "pass123", "Palapye"},
            {"Tebogo",    "Sithole", "71000006", "tebogo@email.com",    "tebogo",    "pass123", "Serowe"},
            {"Mpho",      "Ndlovu",  "71000007", "mpho@email.com",      "mpho",      "pass123", "Kasane"},
            {"Boitumelo", "Seretse", "71000008", "boitumelo@email.com", "boitumelo", "pass123", "Lobatse"},
            {"Kagiso",    "Tau",     "71000009", "kagiso@email.com",    "kagiso",    "pass123", "Gaborone"},
            {"Naledi",    "Mokoena", "71000010", "naledi@email.com",    "naledi",    "pass123", "Molepolole"}
        };

        for (int i = 0; i < people.length; i++) {
            String[] p = people[i];

            Customer customer = new Customer(i + 1, p[0], p[1], p[2], p[3], p[4], p[5]);
            bank.registerCustomer(customer);

            // everyone gets a savings account
            bank.openAccount(customer, "Savings Account", p[6], 1000.00 + i * 250, "", "");

            // every second customer also has an investment account (minimum BWP 500)
            if (i % 2 == 0) {
                bank.openAccount(customer, "Investment Account", p[6], 5000.00 + i * 100, "", "");
            }

            // every third customer also has a cheque account (needs an employer)
            if (i % 3 == 0) {
                bank.openAccount(customer, "Cheque Account", p[6], 2500.00, "Choppies", p[6]);
            }
        }
    }

    // saves everything in the bank to the database
    private void saveToDatabase(Bank bank, CustomerDAO customerDAO, AccountDAO accountDAO) {
        for (Customer c : bank.getCustomers()) {
            customerDAO.insert(c);
            for (Account a : c.getAccounts()) {
                accountDAO.insert(a, c.getCustomerId());
            }
        }
    }

    // rebuilds the bank from what is saved in the database
    private void loadFromDatabase(Bank bank, CustomerDAO customerDAO, AccountDAO accountDAO) {
        int highest = 1000;
        for (Customer c : customerDAO.findAll()) {
            bank.registerCustomer(c);
            for (Account a : accountDAO.findByCustomer(c.getCustomerId())) {
                bank.openAccount(c, a);
                int number = Integer.parseInt(a.getAccountNumber().substring(4));
                highest = Math.max(highest, number);
            }
        }
        bank.setNextAccountNumber(highest + 1);
    }

    public static void main(String[] args) {
        launch(args);
    }
}