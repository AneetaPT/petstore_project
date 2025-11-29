@names
Feature: Verify Dog Product Names

  Background:
    Given I am on the Dogs category page

  Scenario Outline: Verify expected dog product exists in the list
    When I fetch all dog product names
    Then the product "<product>" should be present

  Examples:
    | product            |
    | Bulldog            |
    | Poodle             |
    | Dalmation          |
    | Golden Retriever   |
    | Labrador Retriever |
    | Chihuahua          |
    | Beagle             |
