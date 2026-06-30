package com.digitalbank.util;
/* This class will be the heart of our application because every DAO class will use it to connect to MySQL. */


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    // Database URL
    private static final String URL = "jdbc:mysql://localhost:3306/digital_banking";

    // Database Username
    private static final String USERNAME = "root";

    // Database Password
    private static final String PASSWORD = "vinay@2004";

    // Method to create database connection
    public static Connection getConnection() {

        Connection connection = null;

        try {

            // Load MySQL JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Establish Connection
            connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);

            System.out.println("Database Connected Successfully...");

        } catch (ClassNotFoundException e) {

            System.out.println("MySQL Driver Not Found.");
            e.printStackTrace();

        } catch (SQLException e) {

            System.out.println("Connection Failed.");
            e.printStackTrace();
        }

        return connection;
    }
}