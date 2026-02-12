Feature: Logout Module

  Scenario: 25 Verify logout functionality
    Given user is logged in
    When user logs out
    Then user should be redirected to login page

  Scenario: 26 Verify session termination after logout
    Given user is logged in
    When user logs out
    And user tries to open accounts overview page directly
    Then user should be redirected to login page