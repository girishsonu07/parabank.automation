Feature: Registration Module

  Scenario: Navigate to user registration page
    Given user is on login page
    When user navigates to registration page
    Then registration page should be opened

  Scenario: Register new user with valid details
    Given user is on login page
    When user navigates to registration page
    And user registers new account with valid details
    Then user registration should be successful

  Scenario: Register user with missing mandatory fields
    Given user is on login page
    When user navigates to registration page
    And user registers new account with missing mandatory fields
    Then user registration should show error

  Scenario: Verify successful registration message
    Given user is on login page
    When user navigates to registration page
    And user registers new account with valid details
    Then registration success message should be displayed