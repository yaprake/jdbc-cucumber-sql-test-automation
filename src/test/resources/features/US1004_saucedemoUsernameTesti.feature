Feature: US1004 Saucedemo username test
  @Smoke4
  Scenario: The username of the record with ID TC04 must be the expected value.
    Given the user connects to the loantech database
    When the user queries the "saucedemo" table
    Then This test confirms that the username of a record with ID value 1005 is "error_user".
    And close the database connection