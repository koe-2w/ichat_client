package com.example.myapplication.app.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Database {
    public static Statement GetDB(String db_url) {
        try {
            Connection conn = DriverManager.getConnection(db_url);
            return conn.createStatement();
        } catch (SQLException e) {}
        return null;
    }
}
