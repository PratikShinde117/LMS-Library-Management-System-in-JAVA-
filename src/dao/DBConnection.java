package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/library_management";
    private static final String USER = "root"; // change if needed
    private static final String PASSWORD = "Pratik@115";

    public static Connection getConnection() {
        try {
            // ✅ Load MySQL JDBC driver (important!)
            Class.forName("com.mysql.cj.jdbc.Driver");

            // ✅ Establish connection
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException e) {
            System.out.println("MySQL JDBC Driver not found. Did you add the .jar to classpath?");
            e.printStackTrace();
            return null;
        } catch (SQLException e) {
            System.out.println("Connection Failed! Check output console");
            e.printStackTrace();
            return null;
        }
    }
}
