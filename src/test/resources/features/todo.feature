 Feature: Todo API
 
  Scenario: Get Todo Details

    Given Todo API is available
    When User sends GET request
    Then Response status code should be 200
    And Response title should be "delectus aut autem"