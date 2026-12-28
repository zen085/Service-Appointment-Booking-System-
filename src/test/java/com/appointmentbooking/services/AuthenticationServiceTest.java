
package com.appointmentbooking.services;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Optional;
import java.util.UUID;

import org.junit.jupiter.api.AfterEach;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.appointmentbooking.config.DatabaseConnection;
import com.appointmentbooking.models.User;

class AuthenticationServiceTest {

    private AuthenticationService authenticationService;
    private String testEmail;

    @BeforeEach
    void setUp() {
        authenticationService = new AuthenticationService();

        testEmail = "auth-test-" + UUID.randomUUID() + "@example.com";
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

    @Test
    void shouldRegisterCustomer() throws SQLException {

        User user = authenticationService.registerCustomer(
                "Test Customer",
                testEmail,
                "SecurePass123",
                "0999000000"
        );

        assertNotNull(user);
        assertTrue(user.getUserId() > 0);
        assertEquals("Test Customer", user.getFullname());
        assertEquals(testEmail, user.getEmail());
        assertEquals("CUSTOMER", user.getRole());

        // Verify that the password was hashed
        assertNotEquals("SecurePass123", user.getPasswordHash());
    }

    @Test
    void shouldRejectDuplicateEmail() throws SQLException {

        authenticationService.registerCustomer(
                "Test Customer",
                testEmail,
                "SecurePass123",
                "0999000000"
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> authenticationService.registerCustomer(
                        "Another Customer",
                        testEmail,
                        "AnotherPass123",
                        "0888000000"
                )
        );
    }

    @Test
    void shouldLoginWithCorrectCredentials() throws SQLException {

        authenticationService.registerCustomer(
                "Test Customer",
                testEmail,
                "SecurePass123",
                "0999000000"
        );

        Optional<User> result = authenticationService.login(
                testEmail,
                "SecurePass123"
        );

        assertTrue(result.isPresent());
        assertEquals(testEmail, result.get().getEmail());
        assertEquals("CUSTOMER", result.get().getRole());
    }

    @Test
    void shouldRejectIncorrectPassword() throws SQLException {

        authenticationService.registerCustomer(
                "Test Customer",
                testEmail,
                "SecurePass123",
                "0999000000"
        );

        Optional<User> result = authenticationService.login(
                testEmail,
                "WrongPassword123"
        );

        assertTrue(result.isEmpty());
    }

    @Test
    void shouldRejectLoginForUnknownEmail() throws SQLException {

        Optional<User> result = authenticationService.login(
                testEmail,
                "SecurePass123"
        );

        assertTrue(result.isEmpty());
    }

    @Test
    void shouldRejectShortRegistrationPassword() {

        assertThrows(
                IllegalArgumentException.class,
                () -> authenticationService.registerCustomer(
                        "Test Customer",
                        testEmail,
                        "short",
                        "0999000000"
                )
        );
    }
}
