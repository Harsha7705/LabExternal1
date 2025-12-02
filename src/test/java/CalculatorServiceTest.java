import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class CalculatorServiceTest {

    CalculatorService calc = new CalculatorService();

    @Test
    public void testAddition() {
        Assertions.assertEquals(10, calc.add(6, 4));
    }

    @Test
    public void testSubtraction() {
        Assertions.assertEquals(2, calc.subtract(6, 4));
    }

    @Test
    public void testMultiplication() {
        Assertions.assertEquals(24, calc.multiply(6, 4));
    }

    @Test
    public void testDivision() {
        Assertions.assertEquals(2, calc.divide(8, 4));
    }

    @Test
    public void testDivisionByZero() {
        Assertions.assertThrows(IllegalArgumentException.class,
                () -> calc.divide(10, 0));
    }
}
