Feature: Home Page Validation

  Background:
    Given I am on the Home page

  Scenario: Verify home page logo is displayed
    Then the home page logo should be visible

  Scenario: Verify OpenCart logo is displayed
    Then the OpenCart logo should be visible

  Scenario: Verify Featured Products section is visible
    Then the featured products section should be visible

  Scenario: Verify currency can be changed to Euro
    When I open the currency dropdown
    And I select Euro currency
    Then the product prices should be updated
