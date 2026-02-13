Feature: US1001 Deposits table amount test
@Smoke1
  Scenario: TC01 Verify records with specific amount values in deposits table
    Given the user connects to the loantech database
    When the user queries the "amount" values from the "deposits" table
    Then 100$ and 500$ between 10 amounts are tested
     And the user closes the database connection