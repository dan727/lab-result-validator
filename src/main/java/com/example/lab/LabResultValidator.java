package com.example.lab;

/**
 * Flags a lab result as LOW, NORMAL, or HIGH against a reference range.
 * Deliberately tiny: the point of this repo is the CI pipeline, not the code.
 */
public class LabResultValidator {

    public enum Flag { LOW, NORMAL, HIGH }

    public Flag evaluate(double value, double low, double high) {
        if (low > high) {
            throw new IllegalArgumentException("Reference range is invalid: low > high");
        }
        if (value < low) {
            return Flag.LOW;
        }
        if (value >= high) {
            return Flag.HIGH;
        }
        return Flag.NORMAL;
    }
}
