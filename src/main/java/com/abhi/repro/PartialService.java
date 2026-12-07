package com.abhi.repro;

/**
 * Repro #4825: 20+ new lines, about half covered by PartialServiceTest.
 * Real coverage on new code ~50%: below SonarQube's 80% gate, above the custom threshold of 2.
 */
public class PartialService {

    // ---- covered by PartialServiceTest ----
    public int add(int a, int b) {
        int result = a + b;
        return result;
    }

    public int multiply(int a, int b) {
        int result = a * b;
        return result;
    }

    public String label(int x) {
        String prefix = "value-";
        return prefix + x;
    }

    public boolean isPositive(int x) {
        boolean positive = x > 0;
        return positive;
    }

    public int max(int a, int b) {
        int m = Math.max(a, b);
        return m;
    }

    // ---- NOT covered ----
    public int subtract(int a, int b) {
        int result = a - b;
        return result;
    }

    public int divide(int a, int b) {
        int result = a / b;
        return result;
    }

    public String reverse(String s) {
        String r = new StringBuilder(s).reverse().toString();
        return r;
    }

    public boolean isEven(int x) {
        boolean even = x % 2 == 0;
        return even;
    }

    public int min(int a, int b) {
        int m = Math.min(a, b);
        return m;
    }
}
