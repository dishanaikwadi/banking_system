package database;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

	private static final String URL =
            "jdbc:mysql://localhost:3306/bankdb";

    private static final String USER = "root";

    private static final String PASSWORD = "Disha@2002";

    public static Connection getConnection() {

        try {

            Class.forName(
                    "com.mysql.cj.jdbc.Driver");

            return DriverManager.getConnection(
                    URL,
                    USER,
                    PASSWORD);

        } catch (Exception e) {

            System.out.println(
                    "Database Connection Error : "
                            + e.getMessage());
        }

        return null;
    }


}
