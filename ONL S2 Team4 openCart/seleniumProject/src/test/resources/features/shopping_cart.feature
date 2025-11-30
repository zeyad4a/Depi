Feature: Shopping Cart Functions

  Background:
    Given user is logged in
    And user is on the home page

  Scenario: Check empty shopping cart
    When user navigates to the cart page
    Then cart message should be "Your shopping cart is empty!"

  Scenario: Add product to cart
    When user adds product "iPhone" to cart
    Then success message "Success: You have added iPhone to your shopping cart!" should appear
    And cart should contain product "iPhone"

  Scenario: Remove item from cart
    Given user navigates to the cart page
    When user removes item from cart
    Then cart message should be "Your shopping cart is empty!"
