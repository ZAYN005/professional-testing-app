package com.example.app;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CalculatorUnitTest {

    private final Calculator calc = new Calculator();

    // Equivalence Partitioning & Boundary Value
    @Test
    void testAdd() {
        assertEquals(5, calc.add(2,3));
        assertThrows(ArithmeticException.class, () -> calc.add(Integer.MAX_VALUE, 1));
    }

    @Test
    void testSubtract() {
        assertEquals(0, calc.subtract(1,1));
        assertEquals(-1, calc.subtract(0,1));
    }

    @Test
    void testDivide() {
        assertEquals(2, calc.divide(4,2));
        assertThrows(ArithmeticException.class, () -> calc.divide(4,0));
    }
}