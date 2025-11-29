@update
Feature: Update Cart Functionality

  Background:
        Given I am on the Dogs category page to update cart

  @validUpdate
  Scenario Outline: Update cart with valid quantities
    When I add the product with productId "<productId>" and itemId "<itemId>" to the cart
    And I change the quantity of "<itemId>" to "<newQty>"
    Then the quantity of "<itemId>" should be "<newQty>"

  Examples:
    | productId | itemId | newQty |
    | K9-BD-01      | EST-6  | 2      |
    | K9-BD-01      | EST-6  | 5      |


