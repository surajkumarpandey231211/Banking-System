package dao;

import config.DBConnection;
import model.Account;

import java.sql.*;

public class AccountDAO {

    public int createAccount(Account acc) {
        try (Connection con = DBConnection.getConnection()) {
            String sql = "INSERT INTO account(name, balance) VALUES(?, ?)";
            PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, acc.getName());
            ps.setDouble(2, acc.getBalance());

            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) return rs.getInt(1);

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return -1;
    }

    public Account getAccount(int id) {
        try (Connection con = DBConnection.getConnection()) {
            String sql = "SELECT * FROM account WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Account acc = new Account();
                acc.setId(rs.getInt("id"));
                acc.setName(rs.getString("name"));
                acc.setBalance(rs.getDouble("balance"));
                return acc;
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return null;
    }

    public void updateBalance(int id, double balance) {
        try (Connection con = DBConnection.getConnection()) {
            String sql = "UPDATE account SET balance=? WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setDouble(1, balance);
            ps.setInt(2, id);
            ps.executeUpdate();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}