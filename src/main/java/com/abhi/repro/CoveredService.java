package com.abhi.repro;

/** Repro #4825: new code that IS covered by a test, so new_coverage is above 2%. */
public class CoveredService {

    public int square(int x) {
        return x * x;
    }

    public String greet(String name) {
        return "Hello " + name;
    }
}
