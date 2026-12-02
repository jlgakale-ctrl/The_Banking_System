package dao;

import model.Account;
import model.ChequeAccount;
import model.InvestmentAccount;
import model.SavingsAccount;
import model.Transaction;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

public class AccountDAO {

    private final TransactionDAO transactionDAO = new TransactionDAO();

    // CREATE (also saves the account's transactions, such as the opening deposit)
    public void insert(Account a, int customerId) {
        String sql = "INSERT INTO accounts (account_number, account_type, branch, balance, "
                   + "employer_name, employer_address, customer_id) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = DatabaseManager.getConnection().prepareStatement(sql)) {
            ps.setString(1, a.getAccountNumber());
            ps.setString(2, a.getAccountType());
            ps.setString(3, a.getBranch());
            ps.setDouble(4, a.getBalance());
            if (a instanceof ChequeAccount) {
                ChequeAccount c = (ChequeAccount) a;
                ps.setString(5, c.getEmployerName());
                ps.setString(6, c.getEmployerAddress());
            } else {
                ps.setNull(5, Types.VARCHAR);
                ps.setNull(6, Types.VARCHAR);
            }
            ps.setInt(7, customerId);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Could not save account: " + e.getMessage(), e);
        }

        for (Transaction t : a.getTransactions()) {
            transactionDAO.insert(a.getAccountNumber(), t);
        }
    }

    // READ: all accounts of one customer, rebuilt with balance and history
    public List<Account> findByCustomer(int customerId) {
        List<Account> list = new ArrayList<>();
        String sql = "SELECT * FROM accounts WHERE customer_id = ? ORDER BY account_number";
        try (PreparedStatement ps = DatabaseManager.getConnection().prepareStatement(sql)) {
            ps.setInt(1, customerId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    String number = rs.getString("account_number");
                    String type = rs.getString("account_type");
                    String branch = rs.getString("branch");

                    // build the right kind of account, then restore its saved balance and history
                    Account acc;
                    if (type.equals("Savings Account")) {
                        acc = new SavingsAccount(number, 0, branch);
                    } else if (type.equals("Investment Account")) {
                        acc = new InvestmentAccount(number, 500, branch);
                    } else {
                        acc = new ChequeAccount(number, 0, branch,
                                rs.getString("employer_name"), rs.getString("employer_address"));
                    }
                    acc.restore(rs.getDouble("balance"), transactionDAO.findByAccount(number));
                    list.add(acc);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Could not read accounts: " + e.getMessage(), e);
        }
        return list;
    }

    // UPDATE
    public void updateBalance(Account a) {
        String sql = "UPDATE accounts SET balance = ? WHERE account_number = ?";
        try (PreparedStatement ps = DatabaseManager.getConnection().prepareStatement(sql)) {
            ps.setDouble(1, a.getBalance());
            ps.setString(2, a.getAccountNumber());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Could not update account: " + e.getMessage(), e);
        }
    }

    // DELETE (its transactions are deleted too)
    public void delete(String accountNumber) {
        String sql = "DELETE FROM accounts WHERE account_number = ?";
        try (PreparedStatement ps = DatabaseManager.getConnection().prepareStatement(sql)) {
            ps.setString(1, accountNumber);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Could not delete account: " + e.getMessage(), e);
        }
    }
}