@addtocart
Feature: Add specific item by productId and itemId

  Background:
    Given I am on the Catalog page

  Scenario Outline: Add specified item (productId + itemId) to cart
    When I open product with productId "<productId>"
    And I add the item with itemId "<itemId>" to cart
    Then the cart should contain the item "<itemId>" with quantity is 1

  Examples:
    | productId  | itemId |
    | K9-PO-02   | EST-8  |
