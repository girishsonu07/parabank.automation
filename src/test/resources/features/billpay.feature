Feature: Bill Pay Module

  Scenario: 17 Navigate to bill pay page
    Given user is logged in
    When user navigates to bill pay page
    Then bill pay page should be displayed

  Scenario: 18 Pay bill using valid details
    Given user is logged in
    When user navigates to bill pay page
    And user pays bill with valid details
    Then bill payment confirmation message should be displayed

  Scenario: 19 Pay bill using invalid details
    Given user is logged in
    When user navigates to bill pay page
    And user pays bill with invalid details
    Then bill payment error message should be displayed

  Scenario: 20 Verify bill payment confirmation message
    Given user is logged in
    When user navigates to bill pay page
    And user pays bill with valid details
    Then bill payment confirmation message should be displayed