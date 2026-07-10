Feature: User Management API
  As a QA Engineer
  I want to test the User Management API
  So that I can ensure it works correctly

  Background:
    Given the API base URL is configured

  Scenario: Get existing user successfully
    When I send a GET request to "/users/2"
    Then the response status code should be 200
    And the response should contain field "data.id" with value "2"
    And the response should contain field "data.email" with value "janet.weaver@reqres.in"

  Scenario: Get list of users successfully
    When I send a GET request to "/users?page=1"
    Then the response status code should be 200
    And the response should contain field "total" with value "12"

  Scenario: Get non-existent user returns 404
    When I send a GET request to "/users/999"
    Then the response status code should be 404

  Scenario: Create a new user successfully
    When I send a POST request to "/users" with body:
      """
      {
        "name": "Gaurav",
        "job": "Senior SDET"
      }
      """
    Then the response status code should be 201
    And the response should contain field "name" with value "Gaurav"
    And the response should contain field "job" with value "Senior SDET"

  Scenario: Update an existing user successfully
    When I send a PUT request to "/users/2" with body:
      """
      {
        "name": "Gaurav Updated",
        "job": "Principal SDET"
      }
      """
    Then the response status code should be 200
    And the response should contain field "name" with value "Gaurav Updated"