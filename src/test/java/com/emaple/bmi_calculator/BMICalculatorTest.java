package com.emaple.bmi_calculator;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BMICalculatorTest {

    @Test
    void testUnderweightBMI() {
        assertEquals(
            17.30,
            BMICalculator.calculateBMI(50, 1.70),
            0.01
        );
    }

    @Test
    void testNormalBMI() {
        assertEquals(
            22.86,
            BMICalculator.calculateBMI(70, 1.75),
            0.01
        );
    }

    @Test
    void testOverweightCategory() {
        assertEquals(
            "Overweight",
            BMICalculator.getCategory(27.5)
        );
    }

    @Test
    void testObeseCategory() {
        assertEquals(
            "Obese",
            BMICalculator.getCategory(32.0)
        );
    }

    @Test
    void testZeroWeight() {
        assertThrows(
            IllegalArgumentException.class,
            () -> BMICalculator.calculateBMI(0, 1.75)
        );
    }

    @Test
    void testNegativeHeight() {
        assertThrows(
            IllegalArgumentException.class,
            () -> BMICalculator.calculateBMI(70, -1.75)
        );
    }

    @Test
    void testInvalidBMI() {
        assertThrows(
            IllegalArgumentException.class,
            () -> BMICalculator.getCategory(0)
        );
    }
}
