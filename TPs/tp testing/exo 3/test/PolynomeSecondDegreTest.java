import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PolynomeSecondDegreTest {

    @Test
    public void calculerRacines_deltaPositive_shouldReturnTwoRoots() {
        // Arrange: X^2 + X - 2 = 0 -> roots are -2.0 and 1.0
        PolynomeSecondDegre poly = new PolynomeSecondDegre();

        // Act
        double[] roots = poly.calculerRacines(1, 1, -2);

        // Assert
        assertEquals(2, roots.length, "Should return 2 real roots");
        assertArrayEquals(new double[]{-2.0, 1.0}, roots, 0.0001);
    }

    @Test
    public void calculerRacines_deltaZero_shouldReturnOneRoot() {
        // Arrange: X^2 - 2X + 1 = 0 -> root is 1.0
        PolynomeSecondDegre poly = new PolynomeSecondDegre();

        // Act
        double[] roots = poly.calculerRacines(1, -2, 1);

        // Assert
        assertEquals(1, roots.length, "Should return 1 real root");
        assertArrayEquals(new double[]{1.0}, roots, 0.0001);
    }

    @Test
    public void calculerRacines_deltaNegative_shouldReturnEmptyArray() {
        // Arrange: X^2 + X + 1 = 0 -> no real roots
        PolynomeSecondDegre poly = new PolynomeSecondDegre();

        // Act
        double[] roots = poly.calculerRacines(1, 1, 1);

        // Assert
        assertEquals(0, roots.length, "Should return 0 real roots when delta < 0");
    }

    @Test
    public void calculerRacines_aIsZero_shouldThrowException() {
        // Arrange
        PolynomeSecondDegre poly = new PolynomeSecondDegre();

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            poly.calculerRacines(0, 2, 1);
        }, "Should throw exception when a == 0");
    }
}
