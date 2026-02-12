Feature: Account Overview Module

  Scenario: Verify account overview page after login
    Given user is logged in
    Then account overview page should be displayed

  Scenario: Verify account details and balances are displayed
    Given user is logged in
    Then account details and balances should be displayed