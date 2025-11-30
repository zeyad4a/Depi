Feature: User Registration

  Background:
    Given user is on the registration page

  @priority1
  Scenario: Register with valid data
    When user enters firstname "Sara", lastname "Kamal"
    And user enters email "sara@test00000000000000000.com"
    And user enters password "Test@00000000"
    And user accepts the privacy policy
    And user clicks on continue button
    Then a message "Your Account Has Been Created!" should appear

  @priority2
  Scenario: Register with duplicate email
    When user enters firstname "Sara", lastname "Kamal"
    And user enters email "sara@test00000000000000000.com"
    And user enters password "123hjk"
    And user accepts the privacy policy
    And user clicks on continue button
    Then error "Warning: E-Mail Address is already registered!" should appear
