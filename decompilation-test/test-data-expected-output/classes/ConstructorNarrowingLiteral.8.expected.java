/*
 * Decompiled with CFR.
 */
package org.benf.cfr.tests;

public class ConstructorNarrowingLiteral {
    private final int selected;

    public ConstructorNarrowingLiteral(byte by) {
        this.selected = 1;
    }

    public ConstructorNarrowingLiteral(int n) {
        this.selected = 2;
    }

    public ConstructorNarrowingLiteral(short s, byte by) {
        this.selected = 3;
    }

    private static Limits limits() {
        return new Limits((byte)-42);
    }

    public static int check() {
        return ConstructorNarrowingLiteral.limits().difference + 100 * new ConstructorNarrowingLiteral((byte)-42).selected + 10 * new ConstructorNarrowingLiteral((int)-42).selected + new ConstructorNarrowingLiteral((short)300, (byte)5).selected;
    }

    private static class Limits {
        int difference;

        Limits(byte by) {
            this.difference = -by;
        }
    }
}
