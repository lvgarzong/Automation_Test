@stories
Feature: Sauce Demo actions
  As a user I want to buy items at saucedemo page.

  Scenario: Buy items complete flow
    Given I authenticate on saucedemo page
    When I select 2 items and add them to the cart
    Then I Complete the checkout with first name Laura, last name Garzon and Zip 110721
    And I validate the Thank you for your order! message