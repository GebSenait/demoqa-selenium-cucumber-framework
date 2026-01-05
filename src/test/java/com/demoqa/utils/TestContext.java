package com.demoqa.utils;

public final class TestContext {
    private static final ThreadLocal<TestContext> CTX = ThreadLocal.withInitial(TestContext::new);

    private String username;
    private String password;
    private String validationError;

    private TestContext() {
    }

    public static TestContext get() {
        return CTX.get();
    }

    public static void clear() {
        CTX.remove();
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getValidationError() {
        return validationError;
    }

    public void setValidationError(String validationError) {
        this.validationError = validationError;
    }
}


