package service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import database.DBConnection;

public class LoginService {

	public boolean userLogin(
            long accountNo,
            int pin) {

        try {

            Connection con =
                    DBConnection.getConnection();

            String sql =
                    "select * from accounts " +
                    "where account_no=? and pin=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setLong(1, accountNo);
            ps.setInt(2, pin);

            ResultSet rs =
                    ps.executeQuery();

            return rs.next();

        } catch (Exception e) {

            System.out.println(e);
        }

        return false;
    }

    public boolean adminLogin(
            String id,
            String password) {

        try {

            Connection con =
                    DBConnection.getConnection();

            String sql =
                    "select * from admins " +
                    "where admin_id=? and password=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(1, id);
            ps.setString(2, password);

            ResultSet rs =
                    ps.executeQuery();

            return rs.next();

        } catch (Exception e) {

            System.out.println(e);
        }

        return false;
    }
}





