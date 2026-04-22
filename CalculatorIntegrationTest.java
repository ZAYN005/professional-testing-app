package com.example.app;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CalculatorIntegrationTest {
    private final Calculator calc = new Calculator();

    @Test
    void testMultiplyIntegration() {
        int result = calc.multiply(3, 4);
        assertEquals(12, result);
    }
}