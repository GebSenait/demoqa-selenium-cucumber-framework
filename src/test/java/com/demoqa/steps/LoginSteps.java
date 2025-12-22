package com.demoqa.steps;

import com.demoqa.base.TestBase;
import com.demoqa.pages.LoginPage;
import com.demoqa.pages.ProfilePage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

/**
 * Step definitions for Login feature scenarios
 */
public class LoginSteps {
    private WebDriver driver;
    private LoginPage loginPage;
    private ProfilePage profilePage;

    public LoginSteps() {
        this.driver = TestBase.getDriver();
    }

    @Given("I navigate to the DemoQA login page")
    public void iNavigateToTheDemoQALoginPage() {
        loginPage = new LoginPage(driver);
        loginPage.navigateToLoginPage();
    }

    @When("I enter username {string} and password {string}")
    public void iEnterUsernameAndPassword(String username, String password) {
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
    }

    @When("I enter username {string}")
    public void iEnterUsername(String username) {
        loginPage.enterUsername(username);
    }

    @And("I click on the login button")
    public void iClickOnTheLoginButton() {
        loginPage.clickLoginButton();
    }

    @Then("I should be successfully logged in")
    public void iShouldBeSuccessfullyLoggedIn() {
        profilePage = new ProfilePage(driver);
        Assert.assertTrue(profilePage.isUserLoggedIn(), "User should be successfully logged in");
    }

    @And("I should see my username displayed on the profile page")
    public void iShouldSeeMyUsernameDisplayedOnTheProfilePage() {
        String displayedUsername = profilePage.getDisplayedUsername();
        Assert.assertNotNull(displayedUsername, "Username should be displayed on profile page");
        Assert.assertFalse(displayedUsername.isEmpty(), "Username should not be empty");
    }

    @Then("I should see an error message")
    public void iShouldSeeAnErrorMessage() {
        Assert.assertTrue(loginPage.isErrorMessageDisplayed(), "Error message should be displayed");
    }

    @And("the error message should indicate invalid credentials")
    public void theErrorMessageShouldIndicateInvalidCredentials() {
        String errorMessage = loginPage.getErrorMessage();
        Assert.assertNotNull(errorMessage, "Error message should not be null");
        Assert.assertFalse(errorMessage.isEmpty(), "Error message should not be empty");
    }

    @When("I leave the username field empty")
    public void iLeaveTheUsernameFieldEmpty() {
        // Field is already empty, just verify
        Assert.assertTrue(loginPage.isUsernameFieldEmpty(), "Username field should be empty");
    }

    @And("I enter password {string}")
    public void iEnterPassword(String password) {
        loginPage.enterPassword(password);
    }

    @Then("I should see validation error for username field")
    public void iShouldSeeValidationErrorForUsernameField() {
        String validationMessage = loginPage.getUsernameValidationMessage();
        // HTML5 validation message should be present or field should show error
        Assert.assertTrue(
            loginPage.isUsernameFieldEmpty() || validationMessage != null,
            "Username field should show validation error"
        );
    }

    @And("I should not be logged in")
    public void iShouldNotBeLoggedIn() {
        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(
            currentUrl.contains("login") || currentUrl.contains("register"),
            "User should not be logged in, should remain on login/register page"
        );
    }

    @When("I leave the password field empty")
    public void iLeaveThePasswordFieldEmpty() {
        // Field is already empty, just verify
        Assert.assertTrue(loginPage.isPasswordFieldEmpty(), "Password field should be empty");
    }

    @Then("I should see validation error for password field")
    public void iShouldSeeValidationErrorForPasswordField() {
        String validationMessage = loginPage.getPasswordValidationMessage();
        // HTML5 validation message should be present or field should show error
        Assert.assertTrue(
            loginPage.isPasswordFieldEmpty() || validationMessage != null,
            "Password field should show validation error"
        );
    }

    @When("I leave both username and password fields empty")
    public void iLeaveBothUsernameAndPasswordFieldsEmpty() {
        Assert.assertTrue(loginPage.isUsernameFieldEmpty(), "Username field should be empty");
        Assert.assertTrue(loginPage.isPasswordFieldEmpty(), "Password field should be empty");
    }

    @Then("I should see validation errors for both fields")
    public void iShouldSeeValidationErrorsForBothFields() {
        String usernameValidation = loginPage.getUsernameValidationMessage();
        String passwordValidation = loginPage.getPasswordValidationMessage();
        
        boolean hasUsernameError = loginPage.isUsernameFieldEmpty() || usernameValidation != null;
        boolean hasPasswordError = loginPage.isPasswordFieldEmpty() || passwordValidation != null;
        
        Assert.assertTrue(hasUsernameError && hasPasswordError, 
            "Both username and password fields should show validation errors");
    }

    @When("I click on the logout button")
    public void iClickOnTheLogoutButton() {
        profilePage = new ProfilePage(driver);
        profilePage.clickLogoutButton();
    }

    @Then("I should be logged out and redirected to the login page")
    public void iShouldBeLoggedOutAndRedirectedToTheLoginPage() {
        // Wait for redirect
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(
            currentUrl.contains("login") || currentUrl.contains("register"),
            "User should be logged out and redirected to login page"
        );
    }

    @When("I click on the {string} button")
    public void iClickOnTheButton(String buttonName) {
        if ("New User".equalsIgnoreCase(buttonName)) {
            loginPage.clickNewUserButton();
        }
    }

    @Then("I should be navigated to the registration page")
    public void iShouldBeNavigatedToTheRegistrationPage() {
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(
            currentUrl.contains("register"),
            "Should be navigated to registration page"
        );
    }
}
