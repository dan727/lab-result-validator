package com.example.lab;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class LabResultValidatorTest {

    private final LabResultValidator validator = new LabResultValidator();

    // Glucose reference range 70-99 mg/dL, including the boundary values
    @ParameterizedTest(name = "glucose {0} -> {1}")
    @CsvSource({
            "65,  LOW",
            "70,  NORMAL",
            "85,  NORMAL",
            "99,  NORMAL",
            "140, HIGH"
    })
    void flagsGlucoseAgainstReferenceRange(double value, LabResultValidator.Flag expected) {
        assertEquals(expected, validator.evaluate(value, 70, 99));
    }

    @Test
    void rejectsInvalidReferenceRange() {
        assertThrows(IllegalArgumentException.class, () -> validator.evaluate(80, 99, 70));
    }
}
