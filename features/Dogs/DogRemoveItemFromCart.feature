@remove
Feature: Remove an item from the cart

  Background:
    Given I am on the Dogs category page to remove items

  Scenario: Remove a product from the cart
    When I add product "K9-BD-01" item "EST-6" to the cart
    And I remove item "EST-6" from the cart
    Then the item "EST-6" should no longer be present in the cart
