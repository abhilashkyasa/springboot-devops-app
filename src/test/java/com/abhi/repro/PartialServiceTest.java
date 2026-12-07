package com.abhi.repro;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PartialServiceTest {

    @Test
    void coversHalfOfTheMethods() {
        PartialService p = new PartialService();
        assertEquals(5, p.add(2, 3));
        assertEquals(6, p.multiply(2, 3));
        assertEquals("value-7", p.label(7));
        assertTrue(p.isPositive(1));
        assertEquals(9, p.max(4, 9));
    }
}
