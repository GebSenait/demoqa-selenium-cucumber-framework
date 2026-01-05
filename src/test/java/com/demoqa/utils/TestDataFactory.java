package com.demoqa.utils;

import java.util.UUID;
import java.util.regex.Pattern;

public final class TestDataFactory {
    private static final Pattern EMAIL = Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");

    private TestDataFactory() {
    }

    public static String uniqueUsername() {
        return "user_" + UUID.randomUUID().toString().replace("-", "").substring(0, 10);
    }

    public static String validPassword() {
        // Meets DemoQA API password complexity requirements
        return "Valid1!Pass";
    }

    public static void validateEmailOrThrow(String email) {
        if (email == null || email.isBlank() || !EMAIL.matcher(email.trim()).matches()) {
            throw new IllegalArgumentException("Invalid email format: " + email);
        }
    }
}


