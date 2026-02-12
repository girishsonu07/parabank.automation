Feature: Update Contact Info Module

  Scenario: 21 Navigate to update contact information page
    Given user is logged in
    When user navigates to update contact info page
    Then updated contact information should be visible

  Scenario: 22 Update contact details with valid data
    Given user is logged in
    When user navigates to update contact info page
    And user updates contact info with valid data
    Then contact info update should be successful

  Scenario: 23 Update contact details with invalid data
    Given user is logged in
    When user navigates to update contact info page
    And user updates contact info with invalid data
    Then contact info update error should be shown

  Scenario: 24 Verify updated contact information
    Given user is logged in
    When user navigates to update contact info page
    And user updates contact info with valid data
    Then updated contact information should be visible