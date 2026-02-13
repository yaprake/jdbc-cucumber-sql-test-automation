Feature: Update tests for the US1005 users table
@Smoke5
  Scenario: Scenario: Username update operation should be possible with ID TC05

  Given the user connects to the loantech database
    When the user updates the "username" to "user1313" where "ID" is "13" in the "users" table
    And verifies that the "username" of the record with "ID" "13" in the "users" table is "user1313"
    And close the database connection