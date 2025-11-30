Feature: Account Management

  Background:
    Given I am logged in with email "test123@gmail.com" and password "123456"

  Scenario: Update account information successfully
    When I open the Edit Account page
    And I update account information with:
      | firstName | lastName | email               |
      | Marwan    | Helmy    | marwan@gmail.com    |
    Then I should see a success message containing "successfully updated"

  Scenario: Invalid account information is rejected
    When I open the Edit Account page
    And I update account information with:
      | firstName | lastName | email               |
      | 123$$$    | @#@!$    | marwan@gmail.com    |
    Then I should see a validation error

  Scenario: Change password successfully
    When I open the Change Password page
    And I change my password from "marwan1234" to "marwan1234"
    Then I should see a success message containing "Success"

  Scenario: Change password with mismatch should fail
    When I open the Change Password page
    And I change my password from "marwan1234" to "wrongPassword"
    Then I should see a password mismatch error
