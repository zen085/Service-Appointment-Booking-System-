// package com.appointmentbooking.dao;

// import java.sql.Connection;
// import java.sql.PreparedStatement;
// import java.sql.SQLException;
// import java.util.UUID;

// import org.junit.jupiter.api.AfterEach;
// import static org.junit.jupiter.api.Assertions.assertEquals;
// import static org.junit.jupiter.api.Assertions.assertFalse;
// import static org.junit.jupiter.api.Assertions.assertNotNull;
// import  static org.junit.jupiter.api.Assertions.assertTrue;
// import org.junit.jupiter.api.BeforeEach;
// import org.junit.jupiter.api.Test;

// import com.appointmentbooking.config.DatabaseConnection;
// import com.appointmentbooking.models.User;


// class UserDAOTest {

//     private  UserDAO  userDAO;
//     private String  testEmail;


//     @BeforeEach
//     void setUp(){
//         userDAO = new UserDAO();

//         // generate a test email(unique one)
//         testEmail = "dao-test" + UUID.randomUUID() +"@example.com";


//     }

//     @AfterEach
//     void cleanUp() throws SQLException{
//         String sql = "DELETE FROM users WHERE email = ?";

//         try(
//             Connection connection = DatabaseConnection.getConnection();
//             PreparedStatement statement = connection.prepareStatement(sql)){
//                 statement.setString(1, testEmail);
//                 statement.executeUpdate();

//             }
//     }
//     private User createTestUser(){

//         User user = new User();
        
//         user.setFullname("DAO Test User");
//         user.setEmail(testEmail);
//         user.setPasswordHash("test-has-not");
//         user.setPhone("09999999999");
//         user.setRole("CUSTOMER");
//         user.setBusinessName(null);

//         return  user;
//     }
    
//     @Test
//     void shouldCheckIfEmailExists() throws SQLException {

//         assertFalse(userDAO.emailExists(testEmail));

//         userDAO.createUser(createTestUser());

//         assertTrue(userDAO.emailExists(testEmail));
//     }

//     @Test
//     void shouldFindUserByEmail() throws SQLException {

//         User createdUser = userDAO.createUser(createTestUser());

//         User foundUser = userDAO.findByEmail(testEmail);

//         assertNotNull(foundUser);
//         assertEquals(createdUser.getUserId(), foundUser.getUserId());
//         assertEquals("DAO Test User", foundUser.getFullname());
//         assertEquals(testEmail, foundUser.getEmail());
//         assertEquals("CUSTOMER", foundUser.getRole());
//     }

//     @Test
//     void shouldCreateUser() throws SQLException {

//         User user = createTestUser();

//         User createdUser = userDAO.createUser(user);

//         assertNotNull(createdUser);
//         assertTrue(createdUser.getUserId() > 0);
//         assertNotNull(createdUser.getCreatedAt());
//         assertEquals(testEmail, createdUser.getEmail());
//     }
    
// }


package com.appointmentbooking.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.UUID;

import org.junit.jupiter.api.AfterEach;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.appointmentbooking.config.DatabaseConnection;
import com.appointmentbooking.models.User;

class UserDAOTest {

    private UserDAO userDAO;
    private String testEmail;

    @BeforeEach
    void setUp() {
        userDAO = new UserDAO();

        // Generate a unique email for each test
        testEmail = "dao-test-" + UUID.randomUUID() + "@example.com";
    }

    @AfterEach
    void cleanUp() throws SQLException {

        String sql = "DELETE FROM users WHERE email = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, testEmail);
            statement.executeUpdate();
        }
    }

    private User createTestUser() {

        User user = new User();

        user.setFullname("DAO Test User");
        user.setEmail(testEmail);
        user.setPasswordHash("test-hash-not-a-real-password");
        user.setPhone("0999000000");
        user.setRole("CUSTOMER");
        user.setBusinessName(null);

        return user;
    }

    @Test
    void shouldCheckIfEmailExists() throws SQLException {

        assertFalse(userDAO.emailExists(testEmail));

        userDAO.createUser(createTestUser());

        assertTrue(userDAO.emailExists(testEmail));
    }

    @Test
    void shouldFindUserByEmail() throws SQLException {

        User createdUser = userDAO.createUser(createTestUser());

        User foundUser = userDAO.findByEmail(testEmail);

        assertNotNull(foundUser);
        assertEquals(createdUser.getUserId(), foundUser.getUserId());
        assertEquals("DAO Test User", foundUser.getFullname());
        assertEquals(testEmail, foundUser.getEmail());
        assertEquals("CUSTOMER", foundUser.getRole());
    }

    @Test
    void shouldCreateUser() throws SQLException {

        User user = createTestUser();

        User createdUser = userDAO.createUser(user);

        assertNotNull(createdUser);
        assertTrue(createdUser.getUserId() > 0);
        assertNotNull(createdUser.getCreatedAt());
        assertEquals(testEmail, createdUser.getEmail());
    }
}
