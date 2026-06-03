package service;


import database.DBConnection;
import model.Account;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;



import database.DBConnection;
import model.Account;

import java.sql.*;

import database.DBConnection;
import model.Account;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class AccountService {

    // Create Account
    public boolean createAccount(Account account) {

        String sql =
                "INSERT INTO accounts(account_no,name,pin,balance,account_type) "
                        + "VALUES(?,?,?,?,?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setLong(1, account.getAccountNo());
            ps.setString(2, account.getName());
            ps.setInt(3, account.getPin());
            ps.setDouble(4, account.getBalance());
            ps.setString(5, account.getAccountType());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }

    // Delete Account
    public boolean deleteAccount(long accountNo) {

        String sql =
                "DELETE FROM accounts WHERE account_no=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setLong(1, accountNo);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }

    // Check Balance
    public double getBalance(long accountNo) {

        String sql =
                "SELECT balance FROM accounts WHERE account_no=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setLong(1, accountNo);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                return rs.getDouble("balance");
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return 0;
    }

    // Deposit Money
    public boolean deposit(long accountNo, double amount) {

        String sql =
                "UPDATE accounts SET balance=balance+? WHERE account_no=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, amount);
            ps.setLong(2, accountNo);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }

    // Withdraw Money
    public boolean withdraw(long accountNo, double amount) {

        double balance = getBalance(accountNo);

        if (amount > balance) {

            return false;
        }

        String sql =
                "UPDATE accounts SET balance=balance-? WHERE account_no=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, amount);
            ps.setLong(2, accountNo);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }

    // Transfer Money
    public boolean transfer(long fromAccount,
                            long toAccount,
                            double amount) {

        try (Connection con = DBConnection.getConnection()) {

            con.setAutoCommit(false);

            double balance = getBalance(fromAccount);

            if (amount > balance) {

                return false;
            }

            String debitSql =
                    "UPDATE accounts SET balance=balance-? WHERE account_no=?";

            PreparedStatement debit =
                    con.prepareStatement(debitSql);

            debit.setDouble(1, amount);
            debit.setLong(2, fromAccount);

            debit.executeUpdate();

            String creditSql =
                    "UPDATE accounts SET balance=balance+? WHERE account_no=?";

            PreparedStatement credit =
                    con.prepareStatement(creditSql);

            credit.setDouble(1, amount);
            credit.setLong(2, toAccount);

            credit.executeUpdate();

            con.commit();

            return true;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }

    // Search Account
    public Account findAccount(long accountNo) {

        String sql =
                "SELECT * FROM accounts WHERE account_no=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setLong(1, accountNo);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                return new Account(
                        rs.getLong("account_no"),
                        rs.getString("name"),
                        rs.getInt("pin"),
                        rs.getDouble("balance"),
                        rs.getString("account_type")
                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return null;
    }
}