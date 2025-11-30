Feature: Checkout flow on demo OpenCart

  Background:
    Given I open the login page
    And I login with email "marwan13@gmail.com" and password "marwan-1234"
    And I add product "iPhone" to the cart
    And I open the checkout page

  @smoke
  Scenario: Valid billing details should place the order
    When I fill billing details with:
      | first   | last   | address1   | address2 | city  | postcode | company |
      | Marwan  | Ahmed  | Bani Suif  | Cairo    | Bani suif | 111    | AAAA    |
    And I continue shipping
    And I continue payment
    And I confirm the order
    Then the page title should contain "Your order has been confimed"

  Scenario: Missing required field shows error
    When I fill billing details with:
      | first   | last   | address1   | address2 | city  | postcode | company |
      | Marwan  |        | Bani Suif  | cairo    | Bani Suif | 111    | AAAA    |
    Then I should see an error message that contains "required"

  Scenario: Complete checkout flow places the order
    When I fill billing details with:
      | first   | last   | address1   | address2 | city  | postcode | company |
      | Marwan  | Ahmed  | Bani Suif  | Cairo    | Bani suif | 111    | AAAA    |
    And I continue shipping
    And I continue payment
    And I confirm the order
    Then the page title should contain "Your order has been placed"
