package com.parking.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    private static final String URL =
            "jdbc:mysql://localhost:3306/parking_system";

    private static final String USER =
            "root";

    private static final String PASSWORD =
            "hemu25052023";

    public static Connection getConnection() {

        try {

            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);

            System.out.println("Database Connected Successfully!");

            return con;

        } catch (SQLException e) {

            e.printStackTrace();

            return null;
        }
    }
}