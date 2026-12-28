package com.appointmentbooking.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import  java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;

import com.appointmentbooking.config.DatabaseConnection;
import com.appointmentbooking.models.User;


public class UserDAO {

    // find a user by their email
    public User findByEmail(String email) throws SQLException{
        String sql = """
                SELECT * FROM users
                WHERE email = ?
        """;

        try(Connection connection = DatabaseConnection.getConnection();
            PreparedStatement  statement = connection.prepareStatement(sql))
            {
            
            statement.setString(1, email);

            try(ResultSet result = statement.executeQuery()){
                if(result.next()){
                    return mapUser(result);
                }

            }
        }        

        return null;


    }

    //  check whether an email already exists
    public boolean emailExists(String email) throws SQLException{

        String sql = """
                SELECT EXISTS (
                SELECT 1 FROM users
                WHERE email = ?
                )
        """;

        try(
            Connection connection = DatabaseConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)){
                statement.setString(1, email);

                try(ResultSet result = statement.executeQuery()){
                    
                    if(result.next()){
                        return result.getBoolean(1);
                    }
                }
            }
        
        return false;
    }

    // register a new user
    public User createUser(User user) throws  SQLException{

        String sql = """
                INSERT INTO users(
                full_name,
                email,
                password_hash,
                phone,
                role,
                business_name
                )
                VALUES(?,?,?,?,?,?)
                RETURNING user_id, created_at
        """;

        try(Connection connection = DatabaseConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)){
                statement.setString(1, user.getFullname());
                statement.setString(2, user.getEmail());
                statement.setString(3, user.getPasswordHash());
                statement.setString(4, user.getPhone());
                statement.setString(5, user.getRole());
                statement.setString(6, user.getBusinessName());
                
                try(ResultSet result = statement.executeQuery()){
                    if(result.next()){
                        
                        user.setUserId(result.getInt("user_id"));
                        Timestamp timestamp = result.getTimestamp("created_at");

                        if(timestamp != null){
                            user.setCreatedAt(timestamp.toLocalDateTime());
                        }

                        return  user;

                    }

                }

               

            }
        throw new SQLException("User registration failed.");
    }

    // convert database records into User objects
    private User mapUser(ResultSet result) throws SQLException{

        User user = new User();

        user.setUserId(result.getInt("user_id"));
        user.setFullname(result.getString("full_name"));
        user.setEmail(result.getString("email"));
        user.setPasswordHash(result.getString("password_hash"));
        user.setPhone(result.getString("phone"));
        user.setRole(result.getString("role"));
        user.setBusinessName(result.getString("business_name"));

        Timestamp timestamp = result.getTimestamp("created_at");

        if(timestamp != null){
            user.setCreatedAt(timestamp.toLocalDateTime());
        }

        return user;
        
    }
    
}


