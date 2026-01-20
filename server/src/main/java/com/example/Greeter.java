package com.example;

/**
 * A simple utility class responsible for generating greeting messages.
 * <p>
 * This class is immutable and thread-safe.
 * </p>
 */
public class Greeter {

    /**
     * Creates a new {@code Greeter} instance.
     */
    public Greeter() {
        // No initialization required
    }

    /**
     * Generates a greeting message for the given name.
     *
     * @param someone the name of the person to greet; must not be {@code null}
     * @return a greeting message containing the provided name
     * @throws IllegalArgumentException if {@code someone} is {@code null} or blank
     */
    public String greet(String someone) {
        if (someone == null || someone.isBlank()) {
            throw new IllegalArgumentException("Name to greet must not be null or blank");
        }
        return "Hello, " + someone + "!";
    }
}
