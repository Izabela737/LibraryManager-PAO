package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    private static final String URL =
            "jdbc:oracle:thin:@//localhost:1521/homedb1";
    private static final String USER = "magazin2";
    private static final String PASSWORD = "magazin2";

    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (SQLException e) {
            System.out.println("Eroare la conectare!");
            e.printStackTrace();
            return null;
        }
    }
}