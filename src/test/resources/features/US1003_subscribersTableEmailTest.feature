Feature: US1003 subscribers table email query
  @Smoke3
  Scenario: TC03 test the number of emails of the requested type

    Given user connects to the loantech database
    When the user queries the "email" values from the "subscribers" table
    Then user tests that the number of people with "@hotmail.com" email is more than 3
    And close the database connection
