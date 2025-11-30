Feature: Login Functionality

  Background:
    Given the user opens the login page

  Scenario: Login with valid credentials
    When the user enters email "sara@test00000.com"
    And the user enters password "Test@000000"
    And the user clicks the login button
    Then the user should be redirected to "My Account"

  Scenario: Login with invalid credentials
    When the user enters email "nainauuu@test.com"
    And the user enters password "788#hhKllll"
    And the user clicks the login button
    Then an error message should appear saying "No match for E-Mail Address and/or Password."
