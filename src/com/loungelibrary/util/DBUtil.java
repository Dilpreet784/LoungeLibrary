package com.loungelibrary.util;
import java.sql.Connection;
import java.sql.DriverManager;
public class DBUtil {
    private static final String URL = "jdbc:mysql://localhost:3306/lounge_library";
    private static final String USER = "root";
    private static final String PASSWORD = "Nikki123@";
    public static Connection getConnection() {
        try {
            Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Database connected successfully!");
            return conn;
        } catch (Exception e) {
            System.out.println("Database connection failed!");
            e.printStackTrace();
            return null;
        }
    }
}

