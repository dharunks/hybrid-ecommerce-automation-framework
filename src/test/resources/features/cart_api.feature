
@api
Feature: Shopping Cart API

  Scenario: Retrieve user's cart successfully
    Given the user is authenticated and cart data is available
    When I request the user's cart
    Then the cart response status code should be 200
    And the cart response should contain the success message
    And the cart response should contain cart data

  Scenario: Update cart quantity and restore original quantity
    Given the user is authenticated and cart data is available
    When I increase the quantity of a cart product by one
    Then the cart quantity update response status code should be 200
    And the cart quantity update response should contain the success message
    And I restore the original cart quantity
