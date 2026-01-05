package com.demoqa.steps;

import com.demoqa.pages.LoginPage;
import com.demoqa.pages.ProfilePage;
import com.demoqa.utils.ConfigReader;
import com.demoqa.utils.DemoqaAccountApi;
import com.demoqa.utils.TestContext;
import com.demoqa.utils.TestDataFactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class LoginSteps {
    private final LoginPage loginPage = new LoginPage();
    private final ProfilePage profilePage = new ProfilePage();

    @Given("the user has a registered DemoQA account")
    public void theUserHasARegisteredDemoqaAccount() {
        theUserHasARegisteredDemoqaAccountWithPassword(TestDataFactory.validPassword());
    }

    @Given("the user has a registered DemoQA account with password {string}")
    public void theUserHasARegisteredDemoqaAccountWithPassword(String password) {
        String baseUrl = ConfigReader.get("baseUrl");
        String username = TestDataFactory.uniqueUsername();

        DemoqaAccountApi.createUser(baseUrl, username, password);

        TestContext.get().setUsername(username);
        TestContext.get().setPassword(password);
    }

    @Given("the user is on the login page")
    public void theUserIsOnTheLoginPage() {
        loginPage.open();
    }

    @When("the user logs in with valid credentials")
    public void theUserLogsInWithValidCredentials() {
        loginPage.login(TestContext.get().getUsername(), TestContext.get().getPassword());
    }

    @When("the user logs in with username {string} and password {string}")
    public void theUserLogsInWithUsernameAndPassword(String username, String password) {
        loginPage.login(username, password);
    }

    @Then("the user should be logged in successfully")
    public void theUserShouldBeLoggedInSuccessfully() {
        Assert.assertTrue(
                loginPage.isLoggedIn(TestContext.get().getUsername()),
                "Expected user to be logged in (logout button + username value visible)."
        );
    }

    @Then("the user should be redirected to the Profile page")
    public void theUserShouldBeRedirectedToTheProfilePage() {
        Assert.assertTrue(profilePage.isAt(), "Expected to be on Profile page (/profile) with header 'Profile'.");
    }

    @Then("the profile should display the logged in username")
    public void theProfileShouldDisplayTheLoggedInUsername() {
        String expected = TestContext.get().getUsername();
        String actual = profilePage.getLoggedInUsername();
        Assert.assertEquals(actual, expected, "Expected profile username to match logged in user.");
    }

    @Then("an authentication error message should be displayed")
    public void anAuthenticationErrorMessageShouldBeDisplayed() {
        String msg = loginPage.getErrorMessage();
        Assert.assertTrue(msg != null && msg.toLowerCase().contains("invalid"), "Expected invalid auth error message, but got: " + msg);
    }

    @Then("the login error message should be {string}")
    public void theLoginErrorMessageShouldBe(String expectedMessage) {
        Assert.assertEquals(loginPage.getErrorMessage().trim(), expectedMessage, "Login error message mismatch.");
    }
}


