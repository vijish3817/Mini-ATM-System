package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import model.User;
import util.DBConnection;

public class UserDAO {

    
    public User login(String acc, String pin) {
        User u = null;
        String query = "SELECT id, username, account_number, balance FROM users WHERE account_number=? AND pin=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, acc);
            ps.setString(2, pin);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    u = new User();
                    u.setId(rs.getInt("id"));
                    u.setUsername(rs.getString("username"));
                    u.setAccountNumber(rs.getString("account_number"));
                    u.setBalance(rs.getDouble("balance"));
                }
            }
        } catch (Exception e) {
            System.err.println("Login error: " + e.getMessage());
        }
        return u;
    }

    
    public User signup(String user, String acc, String card, String expiry, String pin, String cvv) {
        User u = null;
        String query = "INSERT INTO users(username, account_number, card_number, expiry_date, pin, cvv, balance) VALUES(?,?,?,?,?,?,?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, user);
            ps.setString(2, acc);
            ps.setString(3, card);
            ps.setString(4, expiry);
            ps.setString(5, pin);
            ps.setString(6, cvv);
            ps.setDouble(7, 10000.00);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                u = new User();
                u.setUsername(user);
                u.setAccountNumber(acc);
                u.setCardnumber(card);
                u.setExpirydate(expiry);
                u.setPin(pin);
                u.setCvv(cvv);
                u.setBalance(10000.00);
            }
        } catch (Exception e) {
            System.err.println("Signup error: " + e.getMessage());
        }
        return u;
    }

    public boolean processTransaction(String accountNumber, double amount, String type) {

        String query = "";

        if ("DEPOSIT".equalsIgnoreCase(type)) {
            query = "UPDATE users SET balance = balance + ? WHERE account_number = ?";
        } 
        else if ("WITHDRAW".equalsIgnoreCase(type)) {
            query = "UPDATE users SET balance = balance - ? WHERE account_number = ? AND balance >= ?";
        } 
        else {
            return false;
        }

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setDouble(1, amount);
            ps.setString(2, accountNumber);

            if ("WITHDRAW".equalsIgnoreCase(type)) {
                ps.setDouble(3, amount); 
            }

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public double getBalance(String acc) {
        double bal = 0;
        String query = "SELECT balance FROM users WHERE account_number=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, acc);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    bal = rs.getDouble("balance");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return bal;
    }
}