Feature: US1002 cron_schedules name test
@Smoke2
  Scenario: TC02 the names in the table should be the expected values
    Given the user connects to the loantech database
    When the user queries the "name" values from the "cron_schedules" table
    Then the name of the 1.  record should be "5 Minutes"
    Then  the name of the 2.  record should be "10 Minutes"
    And close the database connection