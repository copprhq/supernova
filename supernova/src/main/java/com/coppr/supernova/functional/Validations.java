package com.coppr.supernova.functional;

public final class Validations {

    private Validations() {}

    public static <T> Validation<T> required() {
        return value -> value == null ? Violation.Type.MISSING_VALUE.builder().message("Value is required").build() : null;
    }

    public static Validation<String> notBlank() {
        return value -> value == null || value.isBlank() ? Violation.Type.INVALID_VALUE.builder().message("Value cannot be blank")
                .build() : null;
    }

    public static Validation<String> minLength(int length) {
        return value -> value == null || value.length() < length
                ? Violation.Type.INVALID_VALUE.builder().message("Value must contain at least " + length + " characters").build() : null;
    }
}