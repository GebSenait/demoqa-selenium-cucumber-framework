package com.demoqa.pages;

import com.demoqa.base.BasePage;
import com.demoqa.utils.ConfigReader;
import com.demoqa.utils.TestDataFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class RegisterPage extends BasePage {
    private final String baseUrl = ConfigReader.get("baseUrl");

    private final By firstNameInput = By.id("firstname");
    private final By lastNameInput = By.id("lastname");
    private final By userNameInput = By.id("userName");
    private final By passwordInput = By.id("password");
    private final By registerButton = By.id("register");

    // DemoQA uses id="name" for validation/error text in multiple auth pages
    private final By validationMessage = By.id("name");

    public RegisterPage() {
        super(ConfigReader.getLong("explicitWaitSeconds"));
    }

    public void open() {
        driver.get(baseUrl + "/register");
        visible(firstNameInput);
    }

    public void enterWeakPassword(String weakPassword) {
        // Fill required fields first so we can isolate password validation
        type(firstNameInput, "Test");
        type(lastNameInput, "User");
        type(userNameInput, TestDataFactory.uniqueUsername());
        type(passwordInput, weakPassword);
        click(registerButton);
    }

    public void attemptRegisterUsingEmailAsUsername(String email, String password) {
        // DemoQA uses username, but requirement asks for "invalid email format".
        // We treat the username as email-like identifier for data quality validation.
        TestDataFactory.validateEmailOrThrow(email);

        type(firstNameInput, "Test");
        type(lastNameInput, "User");
        type(userNameInput, email);
        type(passwordInput, password);
        click(registerButton);
    }

    public void submitEmptyForm() {
        click(registerButton);
    }

    public void submitWithoutRecaptcha(String firstName, String lastName, String username, String password) {
        type(firstNameInput, firstName);
        type(lastNameInput, lastName);
        type(userNameInput, username);
        type(passwordInput, password);
        click(registerButton);
    }

    public boolean isFirstNameInvalid() {
        return visible(firstNameInput).getAttribute("class").contains("is-invalid");
    }

    public boolean isLastNameInvalid() {
        return visible(lastNameInput).getAttribute("class").contains("is-invalid");
    }

    public boolean isUsernameInvalid() {
        return visible(userNameInput).getAttribute("class").contains("is-invalid");
    }

    public boolean isPasswordInvalid() {
        return visible(passwordInput).getAttribute("class").contains("is-invalid");
    }

    public String getValidationMessage() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(validationMessage));
            wait.until(d -> !textOf(validationMessage).isBlank());
        } catch (TimeoutException ignored) {
        }
        return textOf(validationMessage);
    }
}


