@birdsnames
Feature: Verify birds Product Names

  Background:
    Given I am on the Birds category page

  Scenario Outline: Verify expected birds product exists in the list
    When I fetch all birds product names
    Then the product "<product>" should be present in birds page

  Examples:
    | product            |
    | Amazon Parrot            |
    | Finch             |
