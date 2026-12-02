package dao;

import model.Transaction;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class TransactionDAO {

    // CREATE
    public void insert(String accountNumber, Transaction t) {
        String sql = "INSERT INTO transactions (account_number, tx_type, amount, description, tx_date) "
                   + "VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement ps = DatabaseManager.getConnection().prepareStatement(sql)) {
            ps.setString(1, accountNumber);
            ps.setString(2, t.getTransactionType());
            ps.setDouble(3, t.getAmount());
            ps.setString(4, t.getDescription());
            ps.setTimestamp(5, Timestamp.valueOf(t.getTransactionDate()));
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Could not save transaction: " + e.getMessage(), e);
        }
    }

    // READ (oldest first)
    public List<Transaction> findByAccount(String accountNumber) {
        List<Transaction> list = new ArrayList<>();
        String sql = "SELECT * FROM transactions WHERE account_number = ? ORDER BY id";
        try (PreparedStatement ps = DatabaseManager.getConnection().prepareStatement(sql)) {
            ps.setString(1, accountNumber);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new Transaction(
                        rs.getInt("id"),
                        rs.getString("tx_type"),
                        rs.getDouble("amount"),
                        rs.getString("description"),
                        rs.getTimestamp("tx_date").toLocalDateTime()));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Could not read transactions: " + e.getMessage(), e);
        }
        return list;
    }

    // DELETE all of one account's transactions
    public void deleteByAccount(String accountNumber) {
        String sql = "DELETE FROM transactions WHERE account_number = ?";
        try (PreparedStatement ps = DatabaseManager.getConnection().prepareStatement(sql)) {
            ps.setString(1, accountNumber);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Could not delete transactions: " + e.getMessage(), e);
        }
    }
}