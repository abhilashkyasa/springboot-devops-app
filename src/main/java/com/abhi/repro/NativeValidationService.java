package com.abhi.repro;

/**
 * Native-step validation for the #4825 fix: 20+ new lines, about half covered by NativeValidationServiceTest.
 */
public class NativeValidationService {

    // ---- covered ----
    public int plusOne(int x) {
        int r = x + 1;
        return r;
    }

    public int twice(int x) {
        int r = x * 2;
        return r;
    }

    public String tag(String s) {
        String r = "[" + s + "]";
        return r;
    }

    public boolean isZero(int x) {
        boolean z = x == 0;
        return z;
    }

    public int abs(int x) {
        int r = Math.abs(x);
        return r;
    }

    // ---- NOT covered ----
    public int minusOne(int x) {
        int r = x - 1;
        return r;
    }

    public int half(int x) {
        int r = x / 2;
        return r;
    }

    public String upper(String s) {
        String r = s.toUpperCase();
        return r;
    }

    public boolean isNegative(int x) {
        boolean n = x < 0;
        return n;
    }

    public int cube(int x) {
        int r = x * x * x;
        return r;
    }
}
