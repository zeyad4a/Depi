Feature: Order History management

  Background:
    Given I am logged in with email "sara@test0000000.com" and password "Test@00000000"
    And I navigate to Order History page

  Scenario: Verify no orders displayed in Order History
    When I view my order history
    Then I should see a message "You have not made any previous orders!"

  Scenario: View first order details
    When I view the first order
    Then the shipping address should be visible
    And the products section should be visible
    And the totals section should be visible
    And the order status should be visible
