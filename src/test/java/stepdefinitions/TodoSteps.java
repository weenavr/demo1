package stepdefinitions;

import static io.restassured.RestAssured.*;
import static org.testng.Assert.assertEquals;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;

public class TodoSteps {

    Response response;

    @Given("Todo API is available")
    public void todo_api_is_available() {

        System.out.println("Todo API is Available");

    }

    @When("User sends GET request")
    public void user_sends_get_request() {

        response = given()

                .when()
                .get("https://jsonplaceholder.typicode.com/todos/1");

    }

    @Then("Response status code should be 200")
    public void response_status_code_should_be_200() {

        assertEquals(response.getStatusCode(), 200);

        System.out.println("Status Code : " + response.getStatusCode());

    }

    @And("Response title should be {string}")
    public void response_title_should_be(String expectedTitle) {

        String actualTitle = response.jsonPath().getString("title");

        assertEquals(actualTitle, expectedTitle);

        System.out.println("Title : " + actualTitle);

    }

}
