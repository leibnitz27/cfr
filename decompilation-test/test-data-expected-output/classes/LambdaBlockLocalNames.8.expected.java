/*
 * Decompiled with CFR.
 */
package org.benf.cfr.tests;

public class LambdaBlockLocalNames {
    public static Runnable nested(StringBuilder stringBuilder) {
        Character c3 = Character.valueOf('a');
        stringBuilder.append(c3);
        return () -> {
            Character c2 = Character.valueOf('b');
            stringBuilder.append(c2);
            Runnable runnable = () -> {
                Character c = Character.valueOf('c');
                stringBuilder.append(c);
            };
            runnable.run();
        };
    }
}
