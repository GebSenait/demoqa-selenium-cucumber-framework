package com.demoqa.steps;

import com.demoqa.pages.LoginPage;
import com.demoqa.pages.RegisterPage;
import com.demoqa.utils.ApiResult;
import com.demoqa.utils.ConfigReader;
import com.demoqa.utils.DemoqaAccountApi;
import com.demoqa.utils.TestContext;
import com.demoqa.utils.TestDataFactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class RegistrationSteps {
    private final RegisterPage registerPage = new RegisterPage();
    private final LoginPage loginPage = new LoginPage();

    @Given("a new unique user is created via the DemoQA Account API")
    public void aNewUniqueUserIsCreatedViaTheDemoqaAccountApi() {
        aNewUniqueUserIsCreatedViaTheDemoqaAccountApiWithPassword(TestDataFactory.validPassword());
    }

    @Given("a new unique user is created via the DemoQA Account API with password {string}")
    public void aNewUniqueUserIsCreatedViaTheDemoqaAccountApiWithPassword(String password) {
        String baseUrl = ConfigReader.get("baseUrl");
        String username = TestDataFactory.uniqueUsername();

        DemoqaAccountApi.createUser(baseUrl, username, password);
        TestContext.get().setUsername(username);
        TestContext.get().setPassword(password);
    }

    @When("the user navigates to the login page")
    public void theUserNavigatesToTheLoginPage() {
        loginPage.open();
    }

    @When("the user logs in with the newly created account")
    public void theUserLogsInWithTheNewlyCreatedAccount() {
        loginPage.login(TestContext.get().getUsername(), TestContext.get().getPassword());
    }

    @Given("the user is on the registration page")
    public void theUserIsOnTheRegistrationPage() {
        registerPage.open();
    }

    @When("the user attempts to register with email {string} and password {string}")
    public void theUserAttemptsToRegisterWithEmailAndPassword(String email, String password) {
        try {
            registerPage.attemptRegisterUsingEmailAsUsername(email, password);
        } catch (IllegalArgumentException e) {
            TestContext.get().setValidationError(e.getMessage());
        }
    }

    @Then("the email format should be rejected by test data validation")
    public void theEmailFormatShouldBeRejectedByTestDataValidation() {
        String err = TestContext.get().getValidationError();
        Assert.assertTrue(err != null && err.toLowerCase().contains("invalid email format"), "Expected email validation error, got: " + err);
    }

    @When("the user enters a weak password {string}")
    public void theUserEntersAWeakPassword(String weakPassword) {
        registerPage.enterWeakPassword(weakPassword);
    }

    @When("the user attempts to create an account via the DemoQA Account API with password {string}")
    public void theUserAttemptsToCreateAnAccountViaTheDemoqaAccountApiWithPassword(String weakPassword) {
        String baseUrl = ConfigReader.get("baseUrl");
        String username = TestDataFactory.uniqueUsername();
        ApiResult res = DemoqaAccountApi.createUserRaw(baseUrl, username, weakPassword);
        TestContext.get().setValidationError(res.message());
    }

    @Then("the API should return a password rules validation message")
    public void theApiShouldReturnAPasswordRulesValidationMessage() {
        String msg = TestContext.get().getValidationError();
        Assert.assertTrue(
                msg != null && msg.toLowerCase().contains("passwords must have at least"),
                "Expected password rules validation message, but got: " + msg
        );
    }

    @Then("the API error message should contain {string}")
    public void theApiErrorMessageShouldContain(String expectedContains) {
        String msg = TestContext.get().getValidationError();
        Assert.assertTrue(
                msg != null && msg.toLowerCase().contains(expectedContains.toLowerCase()),
                "Expected API error message to contain '" + expectedContains + "', but got: " + msg
        );
    }

    @When("the user submits the registration form with empty required fields")
    public void theUserSubmitsTheRegistrationFormWithEmptyRequiredFields() {
        registerPage.submitEmptyForm();
    }

    @Then("the registration form should mark required fields as invalid")
    public void theRegistrationFormShouldMarkRequiredFieldsAsInvalid() {
        Assert.assertTrue(registerPage.isFirstNameInvalid(), "Expected First Name to be marked invalid.");
        Assert.assertTrue(registerPage.isLastNameInvalid(), "Expected Last Name to be marked invalid.");
        Assert.assertTrue(registerPage.isUsernameInvalid(), "Expected Username to be marked invalid.");
        Assert.assertTrue(registerPage.isPasswordInvalid(), "Expected Password to be marked invalid.");
    }

    @When("the user submits the registration form without completing reCaptcha using first name {string}, last name {string}, username {string}, password {string}")
    public void theUserSubmitsTheRegistrationFormWithoutCompletingReCaptchaUsing(
            String firstName,
            String lastName,
            String username,
            String password
    ) {
        String actualUsername = "RANDOM".equalsIgnoreCase(username) ? TestDataFactory.uniqueUsername() : username;
        registerPage.submitWithoutRecaptcha(firstName, lastName, actualUsername, password);
    }

    @Then("the registration page error message should be {string}")
    public void theRegistrationPageErrorMessageShouldBe(String expected) {
        Assert.assertEquals(registerPage.getValidationMessage().trim(), expected, "Registration page error message mismatch.");
    }
}


