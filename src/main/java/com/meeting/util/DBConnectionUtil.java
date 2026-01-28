package com.meeting.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnectionUtil {
    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("✅ MySQL JDBC Driver loaded");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("❌ MySQL Driver not found", e);
        }
    }

    private static final String URL = "jdbc:mysql://localhost:3306/meeting_scheduler_db";
    private static final String USER = "wbuser";
    private static final String PASSWORD = "Wb@12345";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
