package main.najah.test;

import static org.junit.jupiter.api.Assertions.*;

import java.time.Duration;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.MethodOrderer.OrderAnnotation;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.junit.jupiter.api.Timeout;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import main.najah.code.Calculator;

@DisplayName("Calculator Tests")
@TestMethodOrder(OrderAnnotation.class)
public class CalculatorTest {

    Calculator calc;

    @BeforeAll
    static void beforeAll() {
        System.out.println("BeforeAll: starting Calculator tests");
    }

    @AfterAll
    static void afterAll() {
        System.out.println("AfterAll: finished Calculator tests");
    }

    @BeforeEach
    void setUp() {
        calc = new Calculator();
        System.out.println("BeforeEach: setup complete");
    }

    @AfterEach
    void tearDown() {
        System.out.println("AfterEach: test completed");
    }

    @Test
    @Order(1)
    @DisplayName("Test add with normal valid inputs")
    void testAddValid() {
        int result = calc.add(1, 2, 3);

        assertEquals(6, result);
        assertNotEquals(5, result);
    }

    @Test
    @Order(2)
    @DisplayName("Test add with no inputs")
    void testAddEmpty() {
        int result = calc.add();

        assertEquals(0, result);
        assertTrue(result == 0);
    }

    @ParameterizedTest
    @Order(3)
    @CsvSource({
        "1,2,3",
        "5,5,10",
        "-1,1,0",
        "10,20,30"
    })
    @DisplayName("Parameterized test for add")
    void testAddParameterized(int a, int b, int expected) {
        assertEquals(expected, calc.add(a, b));
    }

    @Test
    @Order(4)
    @DisplayName("Test divide with valid values")
    void testDivideValid() {
        int result = calc.divide(10, 2);

        assertEquals(5, result);
        assertTrue(result > 0);
    }

    @Test
    @Order(5)
    @DisplayName("Test divide by zero should throw exception")
    void testDivideByZero() {
        ArithmeticException ex = assertThrows(ArithmeticException.class, () -> calc.divide(10, 0));

        assertEquals("Cannot divide by zero", ex.getMessage());
        assertNotNull(ex);
    }

    @Test
    @Order(6)
    @DisplayName("Test factorial with zero")
    void testFactorialZero() {
        int result = calc.factorial(0);

        assertEquals(1, result);
        assertTrue(result >= 1);
    }

    @Test
    @Order(7)
    @DisplayName("Test factorial with positive number")
    void testFactorialPositive() {
        int result = calc.factorial(5);

        assertEquals(120, result);
        assertNotEquals(24, result);
    }

    @Test
    @Order(8)
    @DisplayName("Test factorial with negative input should throw exception")
    void testFactorialNegative() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> calc.factorial(-1));

        assertEquals("Negative input", ex.getMessage());
        assertNotNull(ex);
    }

    @Test
    @Order(9)
    @Timeout(1)
    @DisplayName("Timeout test using annotation")
    void testFactorialTimeout() {
        int result = calc.factorial(6);
        assertEquals(720, result);
    }

    @Test
    @Order(10)
    @DisplayName("Timeout test using assertTimeout")
    void testAddTimeout() {
        assertTimeout(Duration.ofSeconds(1), () -> {
            int result = calc.add(100, 200, 300);
            assertEquals(600, result);
        });
    }
}