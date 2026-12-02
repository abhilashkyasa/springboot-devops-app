package com.abhi.repro;

/**
 * Repro for ticket #4825 (SonarQube custom coverage threshold).
 * Intentionally NOT covered by any test, to lower overall line coverage.
 * Keep on the repro-4825 branch only - do not merge to main.
 */
public class UncoveredService {

    public int a(int x) {
        if (x > 0) {
            return x * 2;
        }
        return -x;
    }

    public int b(int x) {
        int sum = 0;
        for (int i = 0; i < x; i++) {
            sum += i;
        }
        return sum;
    }

    public String c(String value) {
        if (value == null) {
            return "null";
        }
        return value.trim().toUpperCase();
    }

    public boolean d(int x) {
        return x % 2 == 0 && x > 10;
    }

    public int e(int x, int y) {
        if (x > y) {
            return x - y;
        }
        if (x < y) {
            return y - x;
        }
        return 0;
    }

    public int f(int x) {
        switch (x) {
            case 1:
                return 10;
            case 2:
                return 20;
            case 3:
                return 30;
            default:
                return 0;
        }
    }

    public String g(int score) {
        if (score >= 90) {
            return "A";
        } else if (score >= 75) {
            return "B";
        } else if (score >= 50) {
            return "C";
        }
        return "F";
    }
public int h(int x) {
    if (x > 100) {
        return x / 2;
    }
    if (x < -100) {
        return x * -2;
    }
    return x + 1;
}
}
