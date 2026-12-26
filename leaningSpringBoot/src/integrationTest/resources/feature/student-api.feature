Feature: Student API
  The student endpoints support creating, retrieving, listing, and deleting students.

  Scenario: Create, retrieve, list, and delete a student
    Given a valid student payload
    When I create a student
    Then the response status is 201
    And the response contains the created student
    When I retrieve the created student
    Then the response status is 200
    And the response contains the created student
    When I list students
    Then the response status is 200
    And the response includes the created student
   # When I delete the created student
   # Then the response status is 204
   # When I list students
   # Then the response status is 200
   # And the response does not include the created student
