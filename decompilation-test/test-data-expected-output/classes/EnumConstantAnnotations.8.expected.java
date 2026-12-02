/*
 * Decompiled with CFR.
 */
package org.benf.cfr.tests;

public enum EnumConstantAnnotations {
    @Deprecated
    @Marker(value="first")
    FIRST,
    PLAIN,
    @Marker(value="last")
    LAST{

        public String toString() {
            return "last";
        }
    };


    public static @interface Marker {
        public String value();
    }
}
