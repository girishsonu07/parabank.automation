
@login
Feature: Login Module

  Scenario: Login with valid username and password
    Given user is on login page
    When user enters valid username and password
    Then user should be navigated to accounts overview page

  Scenario: Login with invalid username
    Given user is on login page
    When user enters invalid username and valid password
    Then error message should be displayed for invalid login

  Scenario: Login with invalid password
    Given user is on login page
    When user enters valid username and invalid password
    Then error message should be displayed for invalid login

  Scenario: Login with blank credentials
    Given user is on login page
    When user clicks login without entering credentials
    Then error message should be displayed for invalid login

  Scenario: Verify all UI elements on login page
    Given user is on login page
    Then all login page UI elements should be visible

  Scenario: Verify error message for invalid login
    Given user is on login page
    When user enters invalid username and invalid password
    Then error message should be displayed for invalid login
    
    