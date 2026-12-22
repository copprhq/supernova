package com.coppr.supernova.functional;

@FunctionalInterface
public interface Validation<T> {

    Violation validate(T value);

    default boolean isValid(T value) {
        return validate(value) == null;
    }

    default Validation<T> and(Validation<T> other) {
        return value -> {
            Violation violation = validate(value);

            return violation != null
                    ? violation
                    : other.validate(value);
        };
    }
}