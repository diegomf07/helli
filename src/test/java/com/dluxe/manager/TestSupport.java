package com.dluxe.manager;

public final class TestSupport {
    private TestSupport() {
    }

    public static void assertEquals(Object expected, Object actual) {
        if (expected instanceof Number expectedNumber && actual instanceof Number actualNumber) {
            if (Double.compare(expectedNumber.doubleValue(), actualNumber.doubleValue()) == 0) {
                return;
            }
        }
        if (expected == null ? actual != null : !expected.equals(actual)) {
            throw new AssertionError("Expected " + expected + " but was " + actual);
        }
    }

    public static void assertTrue(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }

    public static void assertThrows(Class<? extends Throwable> expectedType, Runnable action) {
        try {
            action.run();
        } catch (Throwable throwable) {
            if (expectedType.isInstance(throwable)) {
                return;
            }
            throw new AssertionError("Expected " + expectedType.getName() + " but got " + throwable.getClass().getName(), throwable);
        }
        throw new AssertionError("Expected " + expectedType.getName() + " but nothing was thrown");
    }
}
