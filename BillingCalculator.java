package com.naren.billing;

public class BillingCalculator {

    // Returns the amount the patient must pay after insurance coverage.
    public static double patientResponsibility(double billAmount, double coveragePercent) {
        if (billAmount < 0) {
            throw new IllegalArgumentException("Bill amount cannot be negative");
        }
        if (coveragePercent < 0 || coveragePercent > 100) {
            throw new IllegalArgumentException("Coverage must be between 0 and 100");
        }
        double insurancePays = billAmount * coveragePercent / 100.0;
        return billAmount - insurancePays;
    }

    public static void main(String[] args) {
        double bill = 10000;
        double coverage = 80;
        System.out.println("Bill amount: " + bill);
        System.out.println("Insurance coverage: " + coverage + "%");
        System.out.println("Patient pays: " + patientResponsibility(bill, coverage));
    }
}