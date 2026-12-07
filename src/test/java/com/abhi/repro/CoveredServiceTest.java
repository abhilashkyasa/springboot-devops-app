package com.abhi.repro;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CoveredServiceTest {

    @Test
    void squareAndGreet() {
        CoveredService s = new CoveredService();
        assertEquals(9, s.square(3));
        assertEquals("Hello Sephora", s.greet("Sephora"));
    }
}
