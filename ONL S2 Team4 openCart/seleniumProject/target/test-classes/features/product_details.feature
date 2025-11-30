Feature: Product Details Actions

  Background:
    Given user logs in successfully
    And user is on the home page

  Scenario: View details of a product
    When user opens product details for "Canon EOS 5D"
    Then product title should be "Canon EOS 5D"

  Scenario: Add product to compare
    When user opens product details for "iPhone"
    And user clicks compare button for "iPhone"
    Then success message "Success: You have added iPhone to your product comparison!" should appear

  Scenario: Add product to wishlist
    When user opens product details for "iPhone"
    And user clicks wishlist button for "iPhone"
    Then success message "Success: You have added iPhone to your wish list!" should appear
