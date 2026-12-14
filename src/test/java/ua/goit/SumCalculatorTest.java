package ua.goit;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class SumCalculatorTest {
    private SumCalculator calculator;

    @BeforeEach
    public void beforeEach() {
        calculator = new SumCalculator();
    }

    @Test
    void testSum() {
        int result = calculator.sum(5);
        assertEquals(15, result);
    }

    @Test
    void testSumZero() {
        assertThrows(IllegalArgumentException.class, () -> calculator.sum(0));
    }

    @Test
    void testSumOne() {
        int result = calculator.sum(1);
        assertEquals(1, result);
    }

    @Test
    void testSumThree() {
        int result = calculator.sum(3);
        assertEquals(6, result);
    }
}
