package com.skylink.utils;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DBConnection {

    private static Connection connection;

    private DBConnection() {}

    public static Connection getConnection() {

        try {

            if (connection == null || connection.isClosed()) {

                Properties props = new Properties();

                InputStream input =
                        DBConnection.class
                                .getClassLoader()
                                .getResourceAsStream(
                                        "db.properties");

                props.load(input);

                Class.forName(
                        props.getProperty("db.driver"));

                connection =
                        DriverManager.getConnection(
                                props.getProperty("db.url"),
                                props.getProperty("db.username"),
                                props.getProperty("db.password"));

            }

        } catch (Exception e) {

            e.printStackTrace();

        }

        return connection;
    }

    public static void closeConnection() {

        try {

            if (connection != null &&
                    !connection.isClosed()) {

                connection.close();

            }

        } catch (SQLException e) {

            e.printStackTrace();

        }
    }
}