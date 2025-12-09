@catsnames
Feature: Verify Cats Product Names

  Background:
    Given I am on the Cats category page

  Scenario Outline: Verify expected cats product exists in the list
    When I fetch all cats product names
    Then the product "<product>" should be present in cats

  Examples:
    | product            |
    | Manx            |
    | Persian             |