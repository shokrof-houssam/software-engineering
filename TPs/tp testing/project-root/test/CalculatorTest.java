import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CalculatorTest {

    @Test
    public void add_twoPositiveNumbers_shouldReturnSum() {
        // Arrange
        Calculator calc = new Calculator();

        // Act
        int result = calc.add(2, 3);

        // Assert
        assertEquals(5, result, "2 + 3 should equal 5");
    }

    @Test
    public void subtract_twoPositiveNumbers_shouldReturnDifference() {
        // Arrange
        Calculator calc = new Calculator();

        // Act
        int result = calc.subtract(5, 3);

        // Assert
        assertEquals(2, result, "5 - 3 should equal 2");
    }

    @Test
    public void multiply_twoPositiveNumbers_shouldReturnProduct() {
        // Arrange
        Calculator calc = new Calculator();

        // Act
        int result = calc.multiply(4, 3);

        // Assert
        assertEquals(12, result, "4 * 3 should equal 12");
    }

    @Test
    public void divide_twoPositiveNumbers_shouldReturnQuotient() {
        // Arrange
        Calculator calc = new Calculator();

        // Act
        float result = calc.divide(5, 2);

        // Assert
        assertEquals(2.5f, result, 0.001f, "5 / 2 should equal 2.5");
    }

    @Test
    public void divide_byZero_shouldThrowException() {
        // Arrange
        Calculator calc = new Calculator();

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            calc.divide(5, 0);
        }, "Dividing by zero should throw IllegalArgumentException");
    }
}


