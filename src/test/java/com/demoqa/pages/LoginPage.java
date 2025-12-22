package com.demoqa.pages;

import com.demoqa.base.TestBase;
import com.demoqa.utils.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Model class for DemoQA Login Page
 */
public class LoginPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Page Factory Locators
    @FindBy(id = "userName")
    private WebElement usernameField;

    @FindBy(id = "password")
    private WebElement passwordField;

    @FindBy(id = "login")
    private WebElement loginButton;

    @FindBy(id = "name")
    private WebElement errorMessage;

    @FindBy(id = "newUser")
    private WebElement newUserButton;

    @FindBy(id = "output")
    private WebElement errorOutput;

    // Constructor
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        PageFactory.initElements(driver, this);
    }

    /**
     * Navigates to the login page
     */
    public void navigateToLoginPage() {
        driver.get(ConfigReader.getProperty("login.url"));
        waitForPageLoad();
    }

    /**
     * Enters username
     * @param username Username to enter
     */
    public void enterUsername(String username) {
        wait.until(ExpectedConditions.visibilityOf(usernameField));
        usernameField.clear();
        usernameField.sendKeys(username);
    }

    /**
     * Enters password
     * @param password Password to enter
     */
    public void enterPassword(String password) {
        wait.until(ExpectedConditions.visibilityOf(passwordField));
        passwordField.clear();
        passwordField.sendKeys(password);
    }

    /**
     * Clicks the login button
     */
    public void clickLoginButton() {
        wait.until(ExpectedConditions.elementToBeClickable(loginButton));
        loginButton.click();
    }

    /**
     * Performs login with username and password
     * @param username Username
     * @param password Password
     */
    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLoginButton();
    }

    /**
     * Gets error message text
     * @return Error message text
     */
    public String getErrorMessage() {
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(By.id("name")));
            return errorMessage.getText();
        } catch (Exception e) {
            // Try alternative error message location
            try {
                wait.until(ExpectedConditions.presenceOfElementLocated(By.id("output")));
                return errorOutput.getText();
            } catch (Exception ex) {
                return "";
            }
        }
    }

    /**
     * Checks if error message is displayed
     * @return True if error message is displayed
     */
    public boolean isErrorMessageDisplayed() {
        try {
            return errorMessage.isDisplayed() || errorOutput.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Checks if username field is empty
     * @return True if username field is empty
     */
    public boolean isUsernameFieldEmpty() {
        return usernameField.getAttribute("value").isEmpty();
    }

    /**
     * Checks if password field is empty
     * @return True if password field is empty
     */
    public boolean isPasswordFieldEmpty() {
        return passwordField.getAttribute("value").isEmpty();
    }

    /**
     * Gets validation message for username field
     * @return Validation message
     */
    public String getUsernameValidationMessage() {
        return usernameField.getAttribute("validationMessage");
    }

    /**
     * Gets validation message for password field
     * @return Validation message
     */
    public String getPasswordValidationMessage() {
        return passwordField.getAttribute("validationMessage");
    }

    /**
     * Clicks on New User button to navigate to registration
     */
    public void clickNewUserButton() {
        wait.until(ExpectedConditions.elementToBeClickable(newUserButton));
        newUserButton.click();
    }

    /**
     * Checks if login button is enabled
     * @return True if login button is enabled
     */
    public boolean isLoginButtonEnabled() {
        return loginButton.isEnabled();
    }

    /**
     * Waits for page to load completely
     */
    private void waitForPageLoad() {
        wait.until(ExpectedConditions.presenceOfElementLocated(By.id("userName")));
    }

    /**
     * Gets current page URL
     * @return Current page URL
     */
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    /**
     * Gets page title
     * @return Page title
     */
    public String getPageTitle() {
        return driver.getTitle();
    }
}
