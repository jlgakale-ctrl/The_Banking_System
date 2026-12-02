package dao;

import model.Customer;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class CustomerDAO {

    // CREATE
    public void insert(Customer c) {
        String sql = "INSERT INTO customers (customer_id, first_name, surname, phone, email, username, password) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = DatabaseManager.getConnection().prepareStatement(sql)) {
            ps.setInt(1, c.getCustomerId());
            ps.setString(2, c.getFirstName());
            ps.setString(3, c.getSurname());
            ps.setString(4, c.getPhoneNumber());
            ps.setString(5, c.getEmail());
            ps.setString(6, c.getUsername());
            ps.setString(7, c.getPassword());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Could not save customer: " + e.getMessage(), e);
        }
    }

    // READ one
    public Customer findById(int id) {
        String sql = "SELECT * FROM customers WHERE customer_id = ?";
        try (PreparedStatement ps = DatabaseManager.getConnection().prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? toCustomer(rs) : null;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Could not read customer: " + e.getMessage(), e);
        }
    }

    // READ all
    public List<Customer> findAll() {
        List<Customer> list = new ArrayList<>();
        try (Statement st = DatabaseManager.getConnection().createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM customers ORDER BY customer_id")) {
            while (rs.next()) {
                list.add(toCustomer(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Could not read customers: " + e.getMessage(), e);
        }
        return list;
    }

    // UPDATE
    public void update(Customer c) {
        String sql = "UPDATE customers SET first_name = ?, surname = ?, phone = ?, email = ?, "
                   + "username = ?, password = ? WHERE customer_id = ?";
        try (PreparedStatement ps = DatabaseManager.getConnection().prepareStatement(sql)) {
            ps.setString(1, c.getFirstName());
            ps.setString(2, c.getSurname());
            ps.setString(3, c.getPhoneNumber());
            ps.setString(4, c.getEmail());
            ps.setString(5, c.getUsername());
            ps.setString(6, c.getPassword());
            ps.setInt(7, c.getCustomerId());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Could not update customer: " + e.getMessage(), e);
        }
    }

    // DELETE (their accounts and transactions are deleted too)
    public void delete(int id) {
        String sql = "DELETE FROM customers WHERE customer_id = ?";
        try (PreparedStatement ps = DatabaseManager.getConnection().prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Could not delete customer: " + e.getMessage(), e);
        }
    }

    public int count() {
        try (Statement st = DatabaseManager.getConnection().createStatement();
             ResultSet rs = st.executeQuery("SELECT COUNT(*) FROM customers")) {
            rs.next();
            return rs.getInt(1);
        } catch (SQLException e) {
            throw new RuntimeException("Could not count customers: " + e.getMessage(), e);
        }
    }

    private Customer toCustomer(ResultSet rs) throws SQLException {
        return new Customer(
            rs.getInt("customer_id"),
            rs.getString("first_name"),
            rs.getString("surname"),
            rs.getString("phone"),
            rs.getString("email"),
            rs.getString("username"),
            rs.getString("password"));
    }
}