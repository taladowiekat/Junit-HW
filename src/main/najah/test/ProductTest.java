package main.najah.test;

import static org.junit.jupiter.api.Assertions.*;

import java.time.Duration;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.parallel.Execution;
import org.junit.jupiter.api.parallel.ExecutionMode;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import main.najah.code.Product;

@DisplayName("Product Tests")
@Execution(ExecutionMode.CONCURRENT)
public class ProductTest {

    Product p;

    @BeforeEach
    void setUp() {
        p = new Product("Laptop", 1000.0);
    }

    @Test
    @DisplayName("Test constructor with valid input")
    void testConstructorValid() {
        assertAll(
            () -> assertEquals("Laptop", p.getName()),
            () -> assertEquals(1000.0, p.getPrice()),
            () -> assertEquals(0.0, p.getDiscount())
        );
    }

    @Test
    @DisplayName("Test constructor with negative price should throw exception")
    void testConstructorInvalid() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> new Product("Phone", -50));

        assertEquals("Price must be non-negative", ex.getMessage());
        assertNotNull(ex);
    }

    @ParameterizedTest
    @CsvSource({
        "10,900",
        "20,800",
        "50,500",
        "0,1000"
    })
    @DisplayName("Test applyDiscount with valid values")
    void testApplyDiscount(double discount, double expected) {
        p.applyDiscount(discount);

        assertAll(
            () -> assertEquals(discount, p.getDiscount()),
            () -> assertEquals(expected, p.getFinalPrice())
        );
    }

    @Test
    @DisplayName("Test applyDiscount with negative value")
    void testDiscountNegative() {
        assertThrows(IllegalArgumentException.class, () -> p.applyDiscount(-5));
    }

    @Test
    @DisplayName("Test applyDiscount greater than 50")
    void testDiscountTooHigh() {
        assertThrows(IllegalArgumentException.class, () -> p.applyDiscount(60));
    }

    @Test
    @DisplayName("Test getFinalPrice without discount")
    void testFinalPriceNoDiscount() {
        assertEquals(1000.0, p.getFinalPrice());
        assertTrue(p.getFinalPrice() > 0);
    }

    @Test
    @DisplayName("Timeout test for getFinalPrice")
    void testTimeout() {
        assertTimeout(Duration.ofSeconds(1), () -> {
            double result = p.getFinalPrice();
            assertEquals(1000.0, result);
        });
    }

    @Disabled("Intentional failing test - fix by changing expected value")
    @Test
    @DisplayName("Intentional failing test")
    void failingTest() {
        assertEquals("WrongName", p.getName());
    }
}