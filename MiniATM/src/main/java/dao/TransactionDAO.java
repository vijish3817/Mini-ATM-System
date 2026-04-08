package dao;

import java.sql.*;
import java.util.*;

import model.Transaction;
import util.DBConnection;

public class TransactionDAO {

    public static final String TYPE_DEPOSIT = "deposit";
    public static final String TYPE_WITHDRAW = "withdraw";

    
    public void save(String accountNumber, String type, double amount) {

        String query = "INSERT INTO transactions(account_number, transaction_type, amount) VALUES(?,?,?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, accountNumber);
            ps.setString(2, type);
            ps.setDouble(3, amount);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

  
    public List<Transaction> getTransactions(String acc) {

        List<Transaction> list = new ArrayList<>();

        String query = "SELECT * FROM transactions WHERE account_number=? ORDER BY id ASC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, acc);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Transaction t = new Transaction();

                t.setId(rs.getInt("id"));
                t.setType(rs.getString("transaction_type"));
                t.setAmount(rs.getDouble("amount"));
                t.setDate(rs.getTimestamp("created_at"));

                list.add(t);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}