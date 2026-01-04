package calculatetdd;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class CalculatorTest {

    Calculator calculator = new Calculator();


    @Test
    public void testAddition() {
        assertEquals(3.0, calculator.calculate("1+2"), 0.0001);
    }

    @Test
    public void testSubtraction() {
        assertEquals(5.0, calculator.calculate("10-5"), 0.0001);
    }

    @Test
    public void testMultiplication() {
        assertEquals(20.0, calculator.calculate("4*5"), 0.0001);
    }

    @Test
    public void testDivision() {
        assertEquals(3.0, calculator.calculate("9/3"), 0.0001);
    }


    @Test
    public void testDecimalAddition() {
        assertEquals(5.7, calculator.calculate("3.5 + 2.2"), 0.0001);
    }

    @Test
    public void testDecimalMultiplication() {
        assertEquals(7.5, calculator.calculate("3.0 * 2.5"), 0.0001);
    }

    @Test
    public void testDecimalDivision() {
        assertEquals(2.5, calculator.calculate("5.0 / 2.0"), 0.0001);
    }


    @Test
    public void testNegativeAtStart() {
        assertEquals(-2.0, calculator.calculate("-5 + 3"), 0.0001);
    }

    @Test
    public void testNegativeAfterOperator() {
        assertEquals(-6.0, calculator.calculate("3 * -2"), 0.0001);
    }

    @Test
    public void testDoubleNegative() {
        assertEquals(-2.3, calculator.calculate("-3.5 + 1.2"), 0.0001);
    }

    @Test
    public void testNegativeInComplexExpression() {
        assertEquals(1.0, calculator.calculate("5 + -3 - 1"), 0.0001);
    }


    @Test
    public void testOperatorPrecedence() {
        assertEquals(13.0, calculator.calculate("1 + 2 * 6"), 0.0001);
    }

    @Test
    public void testComplexExpression() {
        assertEquals(9.0, calculator.calculate("2 + 3 * 4 - 5"), 0.0001);
    }

    @Test
    public void testComplexWithNegativesAndDecimals() {
        assertEquals(7.4, calculator.calculate("2.4 + 3 * 2 - 1"), 0.0001);
    }


    @Test
    public void testWhitespaceIgnored() {
        assertEquals(4.0, calculator.calculate(" 1 + 2 + 1 "), 0.0001);
    }

    @Test(expected = ArithmeticException.class)
    public void testDivisionByZero() {
        calculator.calculate("8/0");
    }
}