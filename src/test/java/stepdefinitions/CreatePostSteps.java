package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class CreatePostSteps {

    Response response;

    String requestBody;

    @Given("User prepares a new post request")
    public void prepareRequest() {

        requestBody = """
                {
                  "title":"Learn API Testing",
                  "body":"Practicing API testing with JSONPlaceholder",
                  "userId":101
                }
                """;
    }

    @When("User sends POST request to create a post")
    public void sendPostRequest() {

        response = given()
                .header("Content-Type", "application/json")
                .body(requestBody)
                .when()
                .post("https://jsonplaceholder.typicode.com/posts");

    }

    @Then("Response should contain created post data")
    public void verifyResponse() {

        response.then()
                .statusCode(201)
                .body("title", equalTo("Learn API Testing"))
                .body("body", equalTo("Practicing API testing with JSONPlaceholder"))
                .body("userId", equalTo(101));

    }

}