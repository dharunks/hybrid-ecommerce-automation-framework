@api
Feature: Product API

  Scenario: Get all products successfully
    Given the product API endpoint is available
    When I send a GET request to retrieve all products
    Then the API response status code should be 200
    And the response should contain a list of products

  Scenario: Get product details by valid ID
    Given the product API endpoint is available
    When I retrieve a product ID and request its details
    Then the product details response status code should be 200
    And the product details should contain valid information

  
	Scenario: Get product details using an invalid ID
	  Given the product API endpoint is available
	  When I request product details using an invalid ID
	  Then the invalid product response status code should be 500
	  And the response should contain an invalid product ID error
  
    @api
  Scenario: Search products using a valid query
    Given the product API endpoint is available
    When I search for products using the query "iQOO"
    Then the product search response status code should be 200
    And the response should contain matching product suggestions
    And the response should contain at most 7 suggestions

  @api
  Scenario: Search products using an empty query
    Given the product API endpoint is available
    When I search for products using an empty query
    Then the product search response status code should be 200
    And the response should contain an empty suggestions list