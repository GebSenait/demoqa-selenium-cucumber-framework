@auth @registration
Feature: DemoQA Registration
  As a new user
  I want to register
  So that I can log in to DemoQA

  Background:
    Given the user is on the registration page

  @smoke
  Scenario Outline: Successful registration (API) allows login via UI
    Given a new unique user is created via the DemoQA Account API with password "<password>"
    When the user navigates to the login page
    And the user logs in with the newly created account
    Then the user should be redirected to the Profile page
    And the profile should display the logged in username
    Examples:
      | password     |
      | Valid1!Pass  |

  Scenario: Required field validation highlights missing fields
    When the user submits the registration form with empty required fields
    Then the registration form should mark required fields as invalid

  Scenario Outline: Invalid email format is rejected by test data validation
    When the user attempts to register with email "<email>" and password "<password>"
    Then the email format should be rejected by test data validation
    Examples:
      | email        | password     |
      | not-an-email | Valid1!Pass  |

  Scenario Outline: Password rule validation (DemoQA Account API)
    When the user attempts to create an account via the DemoQA Account API with password "<weakPassword>"
    Then the API error message should contain "<expectedMessageContains>"
    Examples:
      | weakPassword | expectedMessageContains         |
      | password     | Passwords must have at least    |

  Scenario Outline: UI blocks registration without reCaptcha verification
    When the user submits the registration form without completing reCaptcha using first name "<firstName>", last name "<lastName>", username "<username>", password "<password>"
    Then the registration page error message should be "<errorMessage>"
    Examples:
      | firstName | lastName | username | password     | errorMessage                           |
      | Test      | User     | RANDOM   | Valid1!Pass  | Please verify reCaptcha to register!   |


