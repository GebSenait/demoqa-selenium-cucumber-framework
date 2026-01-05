@auth
Feature: DemoQA Login
  As a user of DemoQA Book Store
  I want to log in
  So that I can access my profile

  Background:
    Given the user is on the login page

  @smoke @login
  Scenario Outline: Valid login redirects to Profile and shows username
    Given the user has a registered DemoQA account with password "<password>"
    When the user logs in with valid credentials
    Then the user should be redirected to the Profile page
    And the profile should display the logged in username
    Examples:
      | password     |
      | Valid1!Pass  |

  @login
  Scenario Outline: Invalid credentials shows an error message
    When the user logs in with username "<username>" and password "<password>"
    Then the login error message should be "<errorMessage>"
    Examples:
      | username           | password          | errorMessage                   |
      | invalid_user_12345 | invalid_password  | Invalid username or password!  |