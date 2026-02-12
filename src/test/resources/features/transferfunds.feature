Feature: Transfer Funds Module

  Scenario: 13 Navigate to transfer funds page
    Given user is logged in for transfer module
    When user navigates to transfer funds page
    Then transfer funds page should be displayed

  Scenario: 14 Transfer funds between accounts with valid data
    Given user is logged in for transfer module
    When user navigates to transfer funds page
    And user transfers valid amount
    Then transfer should be successful

  Scenario: 15 Transfer funds with invalid amount
    Given user is logged in for transfer module
    When user navigates to transfer funds page
    And user transfers invalid amount
    Then transfer error message should be shown

  Scenario: 16 Verify success message after fund transfer
    Given user is logged in for transfer module
    When user navigates to transfer funds page
    And user transfers valid amount
    Then transfer should be successful