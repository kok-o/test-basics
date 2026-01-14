package service;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CalculatorTest {

    private final Calculator calculator = new Calculator();

    @Test
    @DisplayName("Addition: 2 + 3 = 5")
    void add_shouldReturnSum() {
        int result = calculator.add(2, 3);
        assertEquals(5, result);
    }

    @Test
    @DisplayName("Subtraction: 5 - 3 = 2")
    void subtract_shouldReturnDifference() {
        int result = calculator.subtract(5, 3);
        assertEquals(2, result);
    }

    @Test
    @DisplayName("Multiplication: 4 * 3 = 12")
    void multiply_shouldReturnProduct() {
        int result = calculator.multiply(4, 3);
        assertEquals(12, result);
    }

    @Test
    @DisplayName("Division: 10 / 2 = 5")
    void divide_shouldReturnQuotient() {
        int result = calculator.divide(10, 2);
        assertEquals(5, result);
    }

    @Test
    @DisplayName("Division by zero should throw ArithmeticException")
    void divide_byZero_shouldThrowException() {
        assertThrows(ArithmeticException.class, () -> calculator.divide(10, 0));
    }
}

