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
 * Page Object Model class for DemoQA Registration Page
 */
public class RegistrationPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Page Factory Locators
    @FindBy(id = "firstname")
    private WebElement firstNameField;

    @FindBy(id = "lastname")
    private WebElement lastNameField;

    @FindBy(id = "userName")
    private WebElement userNameField;

    @FindBy(id = "password")
    private WebElement passwordField;

    @FindBy(id = "register")
    private WebElement registerButton;

    @FindBy(id = "gotologin")
    private WebElement backToLoginButton;

    @FindBy(id = "name")
    private WebElement errorMessage;

    @FindBy(css = "div.recaptcha-checkbox-border")
    private WebElement recaptchaCheckbox;

    // Constructor
    public RegistrationPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        PageFactory.initElements(driver, this);
    }

    /**
     * Navigates to the registration page
     */
    public void navigateToRegistrationPage() {
        driver.get(ConfigReader.getProperty("register.url"));
        waitForPageLoad();
    }

    /**
     * Enters first name
     * @param firstName First name to enter
     */
    public void enterFirstName(String firstName) {
        wait.until(ExpectedConditions.visibilityOf(firstNameField));
        firstNameField.clear();
        firstNameField.sendKeys(firstName);
    }

    /**
     * Enters last name
     * @param lastName Last name to enter
     */
    public void enterLastName(String lastName) {
        wait.until(ExpectedConditions.visibilityOf(lastNameField));
        lastNameField.clear();
        lastNameField.sendKeys(lastName);
    }

    /**
     * Enters username
     * @param userName Username to enter
     */
    public void enterUserName(String userName) {
        wait.until(ExpectedConditions.visibilityOf(userNameField));
        userNameField.clear();
        userNameField.sendKeys(userName);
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
     * Clicks the register button
     */
    public void clickRegisterButton() {
        wait.until(ExpectedConditions.elementToBeClickable(registerButton));
        registerButton.click();
    }

    /**
     * Performs registration with all required fields
     * @param firstName First name
     * @param lastName Last name
     * @param userName Username
     * @param password Password
     */
    public void register(String firstName, String lastName, String userName, String password) {
        enterFirstName(firstName);
        enterLastName(lastName);
        enterUserName(userName);
        enterPassword(password);
        clickRegisterButton();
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
            return "";
        }
    }

    /**
     * Checks if error message is displayed
     * @return True if error message is displayed
     */
    public boolean isErrorMessageDisplayed() {
        try {
            return errorMessage.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Checks if first name field is empty
     * @return True if first name field is empty
     */
    public boolean isFirstNameFieldEmpty() {
        return firstNameField.getAttribute("value").isEmpty();
    }

    /**
     * Checks if last name field is empty
     * @return True if last name field is empty
     */
    public boolean isLastNameFieldEmpty() {
        return lastNameField.getAttribute("value").isEmpty();
    }

    /**
     * Checks if username field is empty
     * @return True if username field is empty
     */
    public boolean isUserNameFieldEmpty() {
        return userNameField.getAttribute("value").isEmpty();
    }

    /**
     * Checks if password field is empty
     * @return True if password field is empty
     */
    public boolean isPasswordFieldEmpty() {
        return passwordField.getAttribute("value").isEmpty();
    }

    /**
     * Gets validation message for first name field
     * @return Validation message
     */
    public String getFirstNameValidationMessage() {
        return firstNameField.getAttribute("validationMessage");
    }

    /**
     * Gets validation message for last name field
     * @return Validation message
     */
    public String getLastNameValidationMessage() {
        return lastNameField.getAttribute("validationMessage");
    }

    /**
     * Gets validation message for username field
     * @return Validation message
     */
    public String getUserNameValidationMessage() {
        return userNameField.getAttribute("validationMessage");
    }

    /**
     * Gets validation message for password field
     * @return Validation message
     */
    public String getPasswordValidationMessage() {
        return passwordField.getAttribute("validationMessage");
    }

    /**
     * Clicks on Back to Login button
     */
    public void clickBackToLoginButton() {
        wait.until(ExpectedConditions.elementToBeClickable(backToLoginButton));
        backToLoginButton.click();
    }

    /**
     * Checks if register button is enabled
     * @return True if register button is enabled
     */
    public boolean isRegisterButtonEnabled() {
        return registerButton.isEnabled();
    }

    /**
     * Gets current value of username field
     * @return Username field value
     */
    public String getUsernameValue() {
        return userNameField.getAttribute("value");
    }

    /**
     * Gets current value of password field
     * @return Password field value
     */
    public String getPasswordValue() {
        return passwordField.getAttribute("value");
    }

    /**
     * Waits for page to load completely
     */
    private void waitForPageLoad() {
        wait.until(ExpectedConditions.presenceOfElementLocated(By.id("firstname")));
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
