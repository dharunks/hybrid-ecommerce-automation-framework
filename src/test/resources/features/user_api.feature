@api
Feature: User Login API

  Scenario: Login with valid credentials
    Given the user login API endpoint is available
    When I send a login request with valid credentials
    Then the login response status code should be 200
    And the login response should contain the user details
    And the login response should contain authentication cookies

  Scenario: Login with an incorrect password
    Given the user login API endpoint is available
    When I send a login request with an incorrect password
    Then the login response status code should be 401
    And the login response message should be "Password is incorrect"

  Scenario: Login with an unregistered email
    Given the user login API endpoint is available
    When I send a login request with an unregistered email
    Then the login response status code should be 401
    And the login response message should be "User not found or invalid credentials"