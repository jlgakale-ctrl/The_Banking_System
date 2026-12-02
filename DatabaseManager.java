package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseManager {

    // creates a file called bankdb.db in the project folder
    private static final String URL = "jdbc:sqlite:bankdb.db";
    private static Connection connection;

    public static Connection getConnection() throws SQLException {
        if (connection == null || connection.isClosed()) {
            connection = DriverManager.getConnection(URL);
            // SQLite ignores foreign keys unless this is switched on
            try (Statement st = connection.createStatement()) {
                st.execute("PRAGMA foreign_keys = ON");
            }
        }
        return connection;
    }

    // creates the tables the first time the program runs
    public static void initialise() {
        try (Statement st = getConnection().createStatement()) {

            st.execute("CREATE TABLE IF NOT EXISTS customers ("
                + "customer_id INTEGER PRIMARY KEY,"
                + "first_name VARCHAR(50) NOT NULL,"
                + "surname VARCHAR(50) NOT NULL,"
                + "phone VARCHAR(20),"
                + "email VARCHAR(100),"
                + "username VARCHAR(50) NOT NULL UNIQUE,"
                + "password VARCHAR(50) NOT NULL)");

            st.execute("CREATE TABLE IF NOT EXISTS accounts ("
                + "account_number VARCHAR(20) PRIMARY KEY,"
                + "account_type VARCHAR(30) NOT NULL,"
                + "branch VARCHAR(50),"
                + "balance DECIMAL(15,2) NOT NULL,"
                + "employer_name VARCHAR(100),"
                + "employer_address VARCHAR(100),"
                + "customer_id INTEGER NOT NULL,"
                + "FOREIGN KEY (customer_id) REFERENCES customers(customer_id) ON DELETE CASCADE)");

            st.execute("CREATE TABLE IF NOT EXISTS transactions ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "account_number VARCHAR(20) NOT NULL,"
                + "tx_type VARCHAR(20) NOT NULL,"
                + "amount DECIMAL(15,2) NOT NULL,"
                + "description VARCHAR(100),"
                + "tx_date TIMESTAMP NOT NULL,"
                + "FOREIGN KEY (account_number) REFERENCES accounts(account_number) ON DELETE CASCADE)");

        } catch (SQLException e) {
            throw new RuntimeException("Could not set up the database: " + e.getMessage(), e);
        }
    }
}