package StepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.junit.Assert;
import resources.APIResource;
import resources.TestDataBuild;
import resources.Utils;

import java.io.IOException;

import static io.restassured.RestAssured.*;

public class API01_AuthenticationSteps extends Utils{
    TestDataBuild data = new TestDataBuild();
    RequestSpecification request;
    Response response;
    static String token;

    // Build registration request payload with client name from feature file and a newly generated unique email
    @Given("Registration payload {string} and client Email")
    public void registrationPayloadAndClientEmail(String clientName) throws IOException {
        String clientEmail =generateNewMail(); // generate unique email each run
        request = given().spec(requestSpecs()) // apply common request specs
                         .body(data.registerNewClientPayload(clientName, clientEmail));
    }

    // Call the API endpoint dynamically using resource from Enum and specified HTTP method
    @When("User calls the {string} using Post http request")
    public void userCallsTheUsingPostHttpRequest(String resource) {
        APIResource apiResource = APIResource.valueOf(resource); // get endpoint from Enum
        response = request.when().post(apiResource.getResource());
    }

    // Verify API response status code and extract access token if present
    @Then("The API call is success with status equal {int}")
    public void theAPICallIsSuccessWithStatusEqual(int statusCode) {
        Assert.assertEquals(statusCode,this.response.getStatusCode());// validate status code
       token = getJsonPath(response,"accessToken");  // store token from response body
    }


}
