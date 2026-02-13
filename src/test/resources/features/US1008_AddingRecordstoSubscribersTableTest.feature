Feature:US1008 Subscribers tablosuna kayit ekleme
  @Smoke6
  Scenario:

    Given user connects to the loantech database
    When The user adds a new record to the subscribers table  id  value "41" and the email "jdbcBitti@jdbc.com".
    And verifies that the "email" of the record with "id" "41" in the "subscribers" table is "jdbcBitti@jdbc.com"
    And close the database connection