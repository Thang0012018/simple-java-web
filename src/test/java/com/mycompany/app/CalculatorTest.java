package com.mycompany.app;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class CalculatorTest {

    @Test
    void addReturnsSum() {
        assertEquals(5, Calculator.add(2, 3));
    }

    @Test
    void divideReturnsQuotient() {
        assertEquals(4, Calculator.divide(8, 2));
    }

    @Test
    void divideByZeroThrows() {
        assertThrows(IllegalArgumentException.class, () -> Calculator.divide(1, 0));
    }
}
