package com.demoqa.pages;

import com.demoqa.base.BasePage;
import com.demoqa.utils.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginPage extends BasePage {
    private final String baseUrl = ConfigReader.get("baseUrl");

    private final By usernameInput = By.id("userName");
    private final By passwordInput = By.id("password");
    private final By loginButton = By.id("login");
    private final By errorMessage = By.id("name");

    private final By loggedInUsernameValue = By.id("userName-value");
    private final By logoutButton = By.id("submit");

    public LoginPage() {
        super(ConfigReader.getLong("explicitWaitSeconds"));
    }

    public void open() {
        driver.get(baseUrl + "/login");
        visible(usernameInput);
    }

    public void login(String username, String password) {
        type(usernameInput, username);
        type(passwordInput, password);
        click(loginButton);
        // Wait for either success state or error state to appear
        try {
            wait.until(d ->
                    isVisible(loggedInUsernameValue)
                            || (isVisible(errorMessage) && !textOf(errorMessage).isBlank()));
        } catch (TimeoutException ignored) {
        }
    }

    public String getErrorMessage() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(errorMessage));
        } catch (TimeoutException ignored) {
        }
        return textOf(errorMessage);
    }

    public String getLoggedInUsername() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(loggedInUsernameValue));
        } catch (TimeoutException ignored) {
        }
        return textOf(loggedInUsernameValue).trim();
    }

    public boolean isLoggedIn(String expectedUsername) {
        try {
            return wait.until(d -> {
                String u = textOf(loggedInUsernameValue);
                return isVisible(logoutButton)
                        && u != null
                        && !u.isBlank()
                        && (expectedUsername == null || expectedUsername.isBlank() || u.equalsIgnoreCase(expectedUsername));
            });
        } catch (TimeoutException e) {
            return false;
        }
    }
}


