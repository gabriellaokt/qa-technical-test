Feature: Create Post

  Scenario: Create Post Successfully
    Given User prepares a new post request
    When User sends POST request to create a post
    Then Response should contain created post data