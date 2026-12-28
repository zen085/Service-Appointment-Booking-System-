
package com.appointmentbooking.security;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

class PasswordUtilTest {

    @Test
    void shouldHashPassword() {

        String password = "MyPassword123";

        String hash = PasswordUtil.hashPassword(password);

        assertNotNull(hash);
        assertNotEquals(password, hash);
        assertTrue(hash.startsWith("$2a$12$"));
    }

    @Test
    void shouldVerifyCorrectPassword() {

        String password = "MyPassword123";

        String hash = PasswordUtil.hashPassword(password);

        assertTrue(PasswordUtil.checkPassword(password, hash));
    }

    @Test
    void shouldRejectIncorrectPassword() {

        String hash = PasswordUtil.hashPassword("MyPassword123");

        assertFalse(PasswordUtil.checkPassword("WrongPassword", hash));
    }

    @Test
    void shouldRejectNullPassword() {

        assertFalse(PasswordUtil.checkPassword(null, "somehash"));
    }

    @Test
    void shouldRejectEmptyPasswordWhenHashing() {

        assertThrows(
                IllegalArgumentException.class,
                () -> PasswordUtil.hashPassword("")
        );
    }

    @Test
    void shouldGenerateDifferentHashesForSamePassword() {

        String password = "MyPassword123";

        String firstHash = PasswordUtil.hashPassword(password);
        String secondHash = PasswordUtil.hashPassword(password);

        assertNotEquals(firstHash, secondHash);

        assertTrue(PasswordUtil.checkPassword(password, firstHash));
        assertTrue(PasswordUtil.checkPassword(password, secondHash));
    }
}
