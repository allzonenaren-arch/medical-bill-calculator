package com.naren.billing;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

public class BillingCalculatorTest {

    @Test
    void eightyPercentCoverage() {
        assertEquals(2000.0, BillingCalculator.patientResponsibility(10000, 80), 0.001);
    }

    @Test
    void fullCoverageMeansZeroToPay() {
        assertEquals(0.0, BillingCalculator.patientResponsibility(5000, 100), 0.001);
    }

    @Test
    void noCoverageMeansFullBill() {
        assertEquals(5000.0, BillingCalculator.patientResponsibility(5000, 0), 0.001);
    }

    @Test
    void negativeBillIsRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> BillingCalculator.patientResponsibility(-1, 50));
    }
}