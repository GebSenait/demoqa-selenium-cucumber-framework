@Registration
Feature: DemoQA Registration Functionality
  As a new user of DemoQA application
  I want to register a new account
  So that I can access the application features

  Background:
    Given I navigate to the DemoQA registration page

  @Smoke @Positive
  Scenario: Successful registration with valid data
    When I enter first name "John", last name "Doe", username "newuser_2024" and password "Test@12345"
    And I click on the register button
    Then I should see a success message or be redirected to login page
    And the registration should be completed successfully

  @Negative @Validation
  Scenario: Registration attempt with empty first name field
    When I leave the first name field empty
    And I enter last name "Doe", username "newuser1" and password "Test@12345"
    And I click on the register button
    Then I should see validation error for first name field
    And the registration should not be completed

  @Negative @Validation
  Scenario: Registration attempt with empty last name field
    When I enter first name "John"
    And I leave the last name field empty
    And I enter username "newuser2" and password "Test@12345"
    And I click on the register button
    Then I should see validation error for last name field
    And the registration should not be completed

  @Negative @Validation
  Scenario: Registration attempt with empty username field
    When I enter first name "John" and last name "Doe"
    And I leave the username field empty
    And I enter password "Test@12345"
    And I click on the register button
    Then I should see validation error for username field
    And the registration should not be completed

  @Negative @Validation
  Scenario: Registration attempt with empty password field
    When I enter first name "John", last name "Doe" and username "newuser3"
    And I leave the password field empty
    And I click on the register button
    Then I should see validation error for password field
    And the registration should not be completed

  @Negative @Validation
  Scenario: Registration attempt with all mandatory fields empty
    When I leave all mandatory fields empty
    And I click on the register button
    Then I should see validation errors for all mandatory fields
    And the registration should not be completed

  @Negative @Validation
  Scenario: Registration attempt with invalid email format in username
    When I enter first name "John", last name "Doe", username "invalid-email-format" and password "Test@12345"
    And I click on the register button
    Then I should see validation error indicating invalid username format
    And the registration should not be completed

  @Negative @Validation
  Scenario: Registration attempt with password that doesn't meet requirements
    When I enter first name "John", last name "Doe", username "newuser4" and password "weak"
    And I click on the register button
    Then I should see validation error indicating password requirements not met
    And the registration should not be completed

  @Negative
  Scenario: Registration attempt with duplicate username
    When I enter first name "John", last name "Doe", username "existinguser" and password "Test@12345"
    And I click on the register button
    Then I should see an error message indicating username already exists
    And the registration should not be completed

  @Positive
  Scenario: Navigation from registration to login page
    When I click on the "Back to Login" button
    Then I should be navigated to the login page
