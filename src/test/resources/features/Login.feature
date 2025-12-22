@Login
Feature: DemoQA Login Functionality
  As a user of DemoQA application
  I want to login to my account
  So that I can access my profile and perform authenticated actions

  Background:
    Given I navigate to the DemoQA login page

  @Smoke @Positive
  Scenario: Valid login with correct credentials
    When I enter username "testuser" and password "Test@12345"
    And I click on the login button
    Then I should be successfully logged in
    And I should see my username displayed on the profile page

  @Negative
  Scenario: Invalid login with incorrect username
    When I enter username "invaliduser" and password "Test@12345"
    And I click on the login button
    Then I should see an error message
    And the error message should indicate invalid credentials

  @Negative
  Scenario: Invalid login with incorrect password
    When I enter username "testuser" and password "WrongPassword123"
    And I click on the login button
    Then I should see an error message
    And the error message should indicate invalid credentials

  @Negative
  Scenario: Invalid login with both incorrect username and password
    When I enter username "invaliduser" and password "WrongPassword123"
    And I click on the login button
    Then I should see an error message
    And the error message should indicate invalid credentials

  @Negative @Validation
  Scenario: Login attempt with empty username field
    When I leave the username field empty
    And I enter password "Test@12345"
    And I click on the login button
    Then I should see validation error for username field
    And I should not be logged in

  @Negative @Validation
  Scenario: Login attempt with empty password field
    When I enter username "testuser"
    And I leave the password field empty
    And I click on the login button
    Then I should see validation error for password field
    And I should not be logged in

  @Negative @Validation
  Scenario: Login attempt with both username and password fields empty
    When I leave both username and password fields empty
    And I click on the login button
    Then I should see validation errors for both fields
    And I should not be logged in

  @Positive
  Scenario: Successful logout after login
    When I enter username "testuser" and password "Test@12345"
    And I click on the login button
    Then I should be successfully logged in
    When I click on the logout button
    Then I should be logged out and redirected to the login page

  @Positive
  Scenario: Navigation from login to registration page
    When I click on the "New User" button
    Then I should be navigated to the registration page
