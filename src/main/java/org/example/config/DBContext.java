package org.example.config;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBContext {

    private static DBContext instance;

    private static final String URL = "jdbc:mysql://localhost:3306/cyberGaming";
    private static final String USER = "root";
    private static final String PASSWORD = "123456";
    private DBContext() {}

    public static DBContext getInstance() {
        if (instance == null) {
            instance = new DBContext();
        }
        return instance;
    }
    public Connection getConnection() {
        try {
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}