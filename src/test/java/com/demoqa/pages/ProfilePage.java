package com.demoqa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Model class for DemoQA Profile Page (after successful login)
 */
public class ProfilePage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Page Factory Locators
    @FindBy(id = "userName-value")
    private WebElement userNameValue;

    @FindBy(id = "submit")
    private WebElement logoutButton;

    @FindBy(css = "div.text-center.button")
    private WebElement logoutButtonAlt;

    // Constructor
    public ProfilePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        PageFactory.initElements(driver, this);
    }

    /**
     * Checks if user is logged in by verifying username display
     * @return True if username is displayed
     */
    public boolean isUserLoggedIn() {
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(By.id("userName-value")));
            return userNameValue.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Gets the displayed username
     * @return Username text
     */
    public String getDisplayedUsername() {
        try {
            wait.until(ExpectedConditions.visibilityOf(userNameValue));
            return userNameValue.getText();
        } catch (Exception e) {
            return "";
        }
    }

    /**
     * Clicks the logout button
     */
    public void clickLogoutButton() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(logoutButton));
            logoutButton.click();
        } catch (Exception e) {
            // Try alternative logout button location
            try {
                wait.until(ExpectedConditions.elementToBeClickable(logoutButtonAlt));
                logoutButtonAlt.click();
            } catch (Exception ex) {
                throw new RuntimeException("Logout button not found", ex);
            }
        }
    }

    /**
     * Performs logout action
     */
    public void logout() {
        clickLogoutButton();
    }

    /**
     * Gets current page URL
     * @return Current page URL
     */
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}
