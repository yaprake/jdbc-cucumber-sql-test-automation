package stepdefinitions;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.*;
import manageQueries.LoantechQueries;
import org.testng.Assert;
import utilities.ReusableMethods;

import java.sql.ResultSet;
import java.sql.SQLException;

public class LoantechStepdefinitions {
    ResultSet resultSet;

    //US1001 Deposits table amount test
    @Given("the user connects to the loantech database")
    public void the_user_connects_to_the_loantech_database() {
        ReusableMethods.getMyConnection();
    }
    @When("the user queries the {string} values from the {string} table")
    public void the_user_queries_the_values_from_the_table(String column, String table) {
        String query = LoantechQueries.tablodanSutunSorgusu(table, column);
        resultSet = ReusableMethods.executeSelectStatement(query);
    }
    @Then("{int}$ and {int}$ between {int} amounts are tested")
    public void $And$BetweenAmountsAreTested(int minPrice, int maxPrice, int recordCount) throws SQLException {
        int count = 0;
        while (resultSet.next()) {
            int amountRecordAtColumn = resultSet.getInt("amount");
            if (amountRecordAtColumn >= minPrice & amountRecordAtColumn <= maxPrice) {
                count++;
            }
        }
        Assert.assertEquals(count, recordCount, "Test Filed");
    }
    @Then("the user closes the database connection")
    public void the_user_closes_the_database_connection() {
        ReusableMethods.closeConnection();
    }


    //US1002_cron_schedulesName

    @Then("the name of the {int}.  record should be {string}")
    public void theNameOfTheRecordShouldBe(int lineNumber, String expectedName) throws SQLException {
        resultSet.absolute(lineNumber);
        String actualName=resultSet.getString("name");
        Assert.assertEquals(actualName,expectedName);
    }

    @And("close the database connection")
    public void closeTheDatabaseConnection() {
        ReusableMethods.closeConnection();
    }

    @Given("user connects to the loantech database")
    public void userConnectsToTheLoantechDatabase() {
    ReusableMethods.getMyConnection();
    }

    @Then("user tests that the number of people with {string} email is more than {int}")
    public void userTestsThatTheNumberOfPeopleWithEmailIsMoreThan(String expectedMail, int recordNumber) throws SQLException {

        int count=0;
        while (resultSet.next()){
            String lineEmail= resultSet.getString("email");
            if(lineEmail.endsWith(expectedMail))
                count++;
        }
        Assert.assertTrue(count >= recordNumber);
        System.out.println(count+"  =  of people with @HOTMAİL.");
    }


    @When("the user queries the {string} table")
    public void the_user_queries_the_table(String table) throws SQLException {

        String query = LoantechQueries.tumTabloSorgusu(table);
        resultSet = ReusableMethods.executeSelectStatement(query);

    }
    @Then("This test confirms that the username of a record with ID value {int} is {string}.")
    public void this_test_confirms_that_the_username_of_a_record_with_id_value_is(Integer givenID, String expectedUserName) throws SQLException {
    while (resultSet.next()){
        int idFromLine= resultSet.getInt("ID");
        String usernameFromLine=resultSet.getString("username");
        if (idFromLine==givenID){
            Assert.assertEquals(usernameFromLine,expectedUserName);
            break;
        }
    }

    }


    // updateColumn → "username" newValue → "user1313" conditionColumn → "id"conditionValue → "13"tableName → "users"
    @When("the user updates the {string} to {string} where {string} is {string} in the {string} table")
    public void the_user_updates_the_to_where_is_in_the_table(String updateColumn, String newValue, String conditionColumn, String conditionValue, String tableName) {
        String query = LoantechQueries.RequestedValueUpdateQuery(tableName,updateColumn,newValue,conditionColumn,conditionValue);
        ReusableMethods.executeUpdateStatement(query);
    }
    @When("verifies that the {string} of the record with {string} {string} in the {string} table is {string}")
    public void verifies_that_the_of_the_record_with_in_the_table_is(String updateColumn, String conditionColum, String conditionValue, String tableName, String newValue) throws SQLException {
        String query = LoantechQueries.RequestValueQuery(
                updateColumn,
                tableName,
                conditionColum,
                conditionValue
        );
        resultSet=ReusableMethods.executeSelectStatement(query);
        resultSet.first();
        String actualColumn=resultSet.getString(updateColumn);
        Assert.assertEquals(actualColumn,newValue);



    }


    @When("The user adds a new record to the subscribers table  id  value {string} and the email {string}.")
    public void theUserAddsANewRecordToTheSubscribersTableIdValueAndTheEmail(String idValue, String emailValue) throws SQLException {
    String query= LoantechQueries.preStaSubscribersAdERecord;
    ReusableMethods.createPreparedStatement(query);
    ReusableMethods.preparedStatement.setString(1,idValue);
    ReusableMethods.preparedStatement.setString(2,emailValue);
    ReusableMethods.preparedStatement.executeUpdate();

    }
}






