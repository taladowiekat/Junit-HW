package main.najah.test;

import static org.junit.jupiter.api.Assertions.*;

import java.time.Duration;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import main.najah.code.UserService;

@DisplayName("UserService Tests")
public class TestUserService {

    UserService userService;

    @BeforeEach
    void setUp() {
        userService = new UserService();
    }

    @Test
    @DisplayName("Test valid email")
    void testValidEmail() {
        boolean result = userService.isValidEmail("test@email.com");

        assertTrue(result);
        assertEquals(true, result);
    }

    @ParameterizedTest
    @ValueSource(strings = {
        "plainaddress",
        "missingdot@test",
        "missingatsign.com"
    })
    @DisplayName("Test invalid email formats")
    void testInvalidEmails(String email) {
        assertFalse(userService.isValidEmail(email));
    }

    @Test
    @DisplayName("Test null email")
    void testNullEmail() {
        boolean result = userService.isValidEmail(null);

        assertFalse(result);
        assertEquals(false, result);
    }

    @Test
    @DisplayName("Test correct authentication")
    void testAuthValid() {
        boolean result = userService.authenticate("admin", "1234");

        assertTrue(result);
        assertEquals(true, result);
    }

    @Test
    @DisplayName("Test wrong username")
    void testWrongUsername() {
        boolean result = userService.authenticate("user", "1234");

        assertFalse(result);
        assertNotEquals(true, result);
    }

    @Test
    @DisplayName("Test wrong password")
    void testWrongPassword() {
        boolean result = userService.authenticate("admin", "wrong");

        assertFalse(result);
        assertNotEquals(true, result);
    }

    @Test
    @DisplayName("Test null authentication")
    void testNullAuth() {
        boolean result = userService.authenticate(null, null);

        assertFalse(result);
        assertEquals(false, result);
    }

    @Test
    @DisplayName("Timeout test for authentication")
    void testTimeout() {
        assertTimeout(Duration.ofSeconds(1), () -> {
            boolean result = userService.authenticate("admin", "1234");
            assertTrue(result);
        });
    }
}