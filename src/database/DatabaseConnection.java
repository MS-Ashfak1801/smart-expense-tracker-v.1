package database;

import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseConnection {

    private static final String URL =
            "jdbc:mysql://127.0.0.1:3306/expense_tracker";

    private static final String USER = "root";

    private static final String PASSWORD = "msashfak@1801";

    public static Connection getConnection() {

        try {

            Connection connection =
                    DriverManager.getConnection(
                            URL,
                            USER,
                            PASSWORD
                    );

            System.out.println("MySQL Connected Successfully");

            return connection;

        } catch (Exception e) {

            System.out.println("Connection Failed");

            e.printStackTrace();

            return null;
        }
    }
}