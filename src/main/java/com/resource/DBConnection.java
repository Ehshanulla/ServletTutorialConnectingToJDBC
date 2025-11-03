package com.resource;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class DBConnection {

    private DBConnection() { }

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("MySQL driver not found!", e);
        }

        String url = "jdbc:mysql://localhost:3306/users_db";
        String user = "root";
        String password = "Yoyohoney@786";

        // Return a fresh connection every time
        return DriverManager.getConnection(url, user, password);
    }
}