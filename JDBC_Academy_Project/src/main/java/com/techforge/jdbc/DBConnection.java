package com.techforge.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    //1.Database  Configuration 
    private static final String DB_URL = "jdbc:mysql://localhost:3306/Vehicle_db";
    private static final String DB_USERNAME = "root";
    private static final String DB_PASSWORD = "Shubham@123";

    //2. Database Connection Method
    public static Connection getConnection() throws SQLException{
        return DriverManager.getConnection(
            DB_URL,
            DB_USERNAME,
            DB_PASSWORD
        );
    }
}