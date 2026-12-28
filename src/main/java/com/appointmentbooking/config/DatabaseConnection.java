package com.appointmentbooking.config;

import  java.sql.Connection;
import  java.sql.DriverManager;
import  java.sql.SQLException;

import io.github.cdimascio.dotenv.Dotenv;

/**
 * DatabaseConnection
 */
public class DatabaseConnection {

    private static final Dotenv dotenv = Dotenv.configure()
        .ignoreIfMissing()
        .load();

    private static final String URL = dotenv.get("DB_URL");
    private static final String USER = dotenv.get(("DB_USER"));
    private static final String PASSWORD = dotenv.get("DB_PASSWORD");

    public static Connection getConnection() throws SQLException{
        if(URL == null || USER == null || PASSWORD == null){
            throw  new IllegalStateException(
                "Database environment variables are not configured."
            );
        }

        return DriverManager.getConnection(URL,USER,PASSWORD);

    }
    
}