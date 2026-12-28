 package com.appointmentbooking;

import java.sql.Connection;
import java.sql.SQLException;

import  static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.fail;
import org.junit.jupiter.api.Test;

import com.appointmentbooking.config.DatabaseConnection;


public class DatabaseConnectionTest {
    
    @Test
    void shouldConnectToDatabase(){
        try (Connection connection = DatabaseConnection.getConnection()){
            assertNotNull(connection);
            assertFalse(connection.isClosed());

            System.out.println("Database connection successful");
        } catch(SQLException e){
            fail("Database connection failed: " + e.getMessage());

        }
    }

    
}


