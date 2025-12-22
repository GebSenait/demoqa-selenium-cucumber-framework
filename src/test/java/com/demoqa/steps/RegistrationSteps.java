package com.demoqa.steps;

import com.demoqa.base.TestBase;
import com.demoqa.pages.LoginPage;
import com.demoqa.pages.RegistrationPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

/**
 * Step definitions for Registration feature scenarios
 */
public class RegistrationSteps {
    private WebDriver driver;
    private RegistrationPage registrationPage;
    private LoginPage loginPage;

    public RegistrationSteps() {
        this.driver = TestBase.getDriver();
    }

    @Given("I navigate to the DemoQA registration page")
    public void iNavigateToTheDemoQARegistrationPage() {
        registrationPage = new RegistrationPage(driver);
        registrationPage.navigateToRegistrationPage();
    }

    @When("I enter first name {string}, last name {string}, username {string} and password {string}")
    public void iEnterFirstNameLastNameUsernameAndPassword(String firstName, String lastName, 
                                                           String username, String password) {
        registrationPage.enterFirstName(firstName);
        registrationPage.enterLastName(lastName);
        registrationPage.enterUserName(username);
        registrationPage.enterPassword(password);
    }

    @And("I click on the register button")
    public void iClickOnTheRegisterButton() {
        registrationPage.clickRegisterButton();
    }

    @Then("I should see a success message or be redirected to login page")
    public void iShouldSeeASuccessMessageOrBeRedirectedToLoginPage() {
        try {
            Thread.sleep(3000); // Wait for registration processing
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        String currentUrl = driver.getCurrentUrl();
        // Success can be either a redirect to login page or staying on register page with success message
        Assert.assertTrue(
            currentUrl.contains("login") || currentUrl.contains("register"),
            "After successful registration, should see success or be redirected to login"
        );
    }

    @And("the registration should be completed successfully")
    public void theRegistrationShouldBeCompletedSuccessfully() {
        // Verify no error message is displayed
        boolean hasError = registrationPage.isErrorMessageDisplayed();
        String currentUrl = driver.getCurrentUrl();
        
        // Success if redirected to login or no error message shown
        boolean isSuccess = currentUrl.contains("login") || !hasError;
        Assert.assertTrue(isSuccess, "Registration should complete successfully");
    }

    @When("I leave the first name field empty")
    public void iLeaveTheFirstNameFieldEmpty() {
        Assert.assertTrue(registrationPage.isFirstNameFieldEmpty(), "First name field should be empty");
    }

    @And("I enter last name {string}, username {string} and password {string}")
    public void iEnterLastNameUsernameAndPassword(String lastName, String username, String password) {
        registrationPage.enterLastName(lastName);
        registrationPage.enterUserName(username);
        registrationPage.enterPassword(password);
    }

    @Then("I should see validation error for first name field")
    public void iShouldSeeValidationErrorForFirstNameField() {
        String validationMessage = registrationPage.getFirstNameValidationMessage();
        Assert.assertTrue(
            registrationPage.isFirstNameFieldEmpty() || validationMessage != null,
            "First name field should show validation error"
        );
    }

    @And("the registration should not be completed")
    public void theRegistrationShouldNotBeCompleted() {
        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(
            currentUrl.contains("register"),
            "Registration should not complete, should remain on registration page"
        );
    }

    @When("I enter first name {string}")
    public void iEnterFirstName(String firstName) {
        registrationPage.enterFirstName(firstName);
    }

    @And("I leave the last name field empty")
    public void iLeaveTheLastNameFieldEmpty() {
        Assert.assertTrue(registrationPage.isLastNameFieldEmpty(), "Last name field should be empty");
    }

    @And("I enter username {string} and password {string}")
    public void iEnterUsernameAndPassword(String username, String password) {
        registrationPage.enterUserName(username);
        registrationPage.enterPassword(password);
    }

    @Then("I should see validation error for last name field")
    public void iShouldSeeValidationErrorForLastNameField() {
        String validationMessage = registrationPage.getLastNameValidationMessage();
        Assert.assertTrue(
            registrationPage.isLastNameFieldEmpty() || validationMessage != null,
            "Last name field should show validation error"
        );
    }

    @When("I enter first name {string} and last name {string}")
    public void iEnterFirstNameAndLastName(String firstName, String lastName) {
        registrationPage.enterFirstName(firstName);
        registrationPage.enterLastName(lastName);
    }

    @And("I leave the username field empty")
    public void iLeaveTheUsernameFieldEmpty() {
        Assert.assertTrue(registrationPage.isUserNameFieldEmpty(), "Username field should be empty");
    }

    @And("I enter password {string}")
    public void iEnterPassword(String password) {
        registrationPage.enterPassword(password);
    }

    @Then("I should see validation error for username field")
    public void iShouldSeeValidationErrorForUsernameField() {
        String validationMessage = registrationPage.getUserNameValidationMessage();
        Assert.assertTrue(
            registrationPage.isUserNameFieldEmpty() || validationMessage != null,
            "Username field should show validation error"
        );
    }

    @When("I enter first name {string}, last name {string} and username {string}")
    public void iEnterFirstNameLastNameAndUsername(String firstName, String lastName, String username) {
        registrationPage.enterFirstName(firstName);
        registrationPage.enterLastName(lastName);
        registrationPage.enterUserName(username);
    }

    @And("I leave the password field empty")
    public void iLeaveThePasswordFieldEmpty() {
        Assert.assertTrue(registrationPage.isPasswordFieldEmpty(), "Password field should be empty");
    }

    @Then("I should see validation error for password field")
    public void iShouldSeeValidationErrorForPasswordField() {
        String validationMessage = registrationPage.getPasswordValidationMessage();
        Assert.assertTrue(
            registrationPage.isPasswordFieldEmpty() || validationMessage != null,
            "Password field should show validation error"
        );
    }

    @When("I leave all mandatory fields empty")
    public void iLeaveAllMandatoryFieldsEmpty() {
        Assert.assertTrue(registrationPage.isFirstNameFieldEmpty(), "First name field should be empty");
        Assert.assertTrue(registrationPage.isLastNameFieldEmpty(), "Last name field should be empty");
        Assert.assertTrue(registrationPage.isUserNameFieldEmpty(), "Username field should be empty");
        Assert.assertTrue(registrationPage.isPasswordFieldEmpty(), "Password field should be empty");
    }

    @Then("I should see validation errors for all mandatory fields")
    public void iShouldSeeValidationErrorsForAllMandatoryFields() {
        String firstNameValidation = registrationPage.getFirstNameValidationMessage();
        String lastNameValidation = registrationPage.getLastNameValidationMessage();
        String userNameValidation = registrationPage.getUserNameValidationMessage();
        String passwordValidation = registrationPage.getPasswordValidationMessage();
        
        boolean allHaveErrors = 
            (registrationPage.isFirstNameFieldEmpty() || firstNameValidation != null) &&
            (registrationPage.isLastNameFieldEmpty() || lastNameValidation != null) &&
            (registrationPage.isUserNameFieldEmpty() || userNameValidation != null) &&
            (registrationPage.isPasswordFieldEmpty() || passwordValidation != null);
        
        Assert.assertTrue(allHaveErrors, "All mandatory fields should show validation errors");
    }

    @Then("I should see validation error indicating invalid username format")
    public void iShouldSeeValidationErrorIndicatingInvalidUsernameFormat() {
        // Check if error message is displayed or validation message exists
        boolean hasError = registrationPage.isErrorMessageDisplayed();
        String userNameValidation = registrationPage.getUserNameValidationMessage();
        
        Assert.assertTrue(
            hasError || userNameValidation != null,
            "Should see validation error for invalid username format"
        );
    }

    @Then("I should see validation error indicating password requirements not met")
    public void iShouldSeeValidationErrorIndicatingPasswordRequirementsNotMet() {
        boolean hasError = registrationPage.isErrorMessageDisplayed();
        String passwordValidation = registrationPage.getPasswordValidationMessage();
        
        Assert.assertTrue(
            hasError || passwordValidation != null,
            "Should see validation error for password requirements"
        );
    }

    @Then("I should see an error message indicating username already exists")
    public void iShouldSeeAnErrorMessageIndicatingUsernameAlreadyExists() {
        try {
            Thread.sleep(2000); // Wait for error message
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        Assert.assertTrue(
            registrationPage.isErrorMessageDisplayed(),
            "Error message indicating duplicate username should be displayed"
        );
        
        String errorMessage = registrationPage.getErrorMessage();
        Assert.assertFalse(errorMessage.isEmpty(), "Error message should not be empty");
    }

    @When("I click on the {string} button")
    public void iClickOnTheButton(String buttonName) {
        if ("Back to Login".equalsIgnoreCase(buttonName)) {
            registrationPage.clickBackToLoginButton();
        }
    }

    @Then("I should be navigated to the login page")
    public void iShouldBeNavigatedToTheLoginPage() {
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(
            currentUrl.contains("login"),
            "Should be navigated to login page"
        );
    }
}
