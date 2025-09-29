package net.javaguides.hrms.util;



import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/hrms";
    private static final String USER = "root";
    private static final String PASSWORD = "Mysql@01";

    private static Connection connection = null;

    public static Connection getConnection() {
        if (connection == null) {
            try {
                Class.forName("com.mysql.cj.jdbc.Driver"); // MySQL 8+ driver
                connection = DriverManager.getConnection(URL, USER, PASSWORD);
                System.out.println("✅ Database connected successfully.");
            } catch (ClassNotFoundException | SQLException e) {
                System.out.println("❌ Database connection failed.");
                e.printStackTrace();
            }
        }
        return connection;
    }
}
