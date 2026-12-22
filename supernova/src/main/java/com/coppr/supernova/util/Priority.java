package com.coppr.supernova.util;

public enum Priority {
    LOWEST(0),
    LOW(1),
    NORMAL(2),
    HIGH(3),
    HIGHEST(4);

    private final int i;

    Priority(int i) {
        this.i = i;
    }

    public int getI() {
        return i;
    }
}
