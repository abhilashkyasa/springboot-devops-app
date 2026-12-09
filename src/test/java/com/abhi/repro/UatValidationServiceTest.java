package com.abhi.repro;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class UatValidationServiceTest {

    @Test
    void coversHalf() {
        UatValidationService u = new UatValidationService();
        assertEquals(3, u.plusOne(2));
        assertEquals(8, u.twice(4));
        assertEquals("[x]", u.tag("x"));
        assertTrue(u.isZero(0));
        assertEquals(5, u.abs(-5));
    }
}
