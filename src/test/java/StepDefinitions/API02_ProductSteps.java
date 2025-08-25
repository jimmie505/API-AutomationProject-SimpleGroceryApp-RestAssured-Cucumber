package StepDefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.assertj.core.api.SoftAssertions;
import org.junit.Assert;
import resources.APIResource;
import resources.Utils;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import static io.restassured.RestAssured.*;

public class API02_ProductSteps extends Utils {
    Response response;
    RequestSpecification request;
    SoftAssertions softAssert = new SoftAssertions();
    String actualProductId;
//TODO : Steps for getting all products

    // Initialize request specification with base URL and common query parameters
    @Given("Base url and query parameters")
    public RequestSpecification base_url_and_query_parameters() throws IOException {
       request = given().spec(requestSpecs()); // load base configuration for request
        return request; // return request spec to be used in forward steps
    }

    // Call the API resource dynamically based on the HTTP method (GET, POST, DELETE, PATCH)
    @When("User calls {string} using {string} http request")
    public void userCallsUsingHttpRequest(String resource, String method) {
        APIResource apiResource = APIResource.valueOf(resource); // resolve resource from enum
        // Execute request according to the provided HTTP method
        if (method.equalsIgnoreCase("GET"))
            response = request.when().get(apiResource.getResource());
        else if (method.equalsIgnoreCase("POST"))
            response = request.when().post(apiResource.getResource());
        else if (method.equalsIgnoreCase("delete"))
            response = request.when().delete(apiResource.getResource());
        else
            response = request.when().patch(apiResource.getResource());

    }

    // Validate that the API response status code matches the expected value
    @Then("The API call is success with status {int}")
    public void the_api_call_is_success_with_status(int int1) {
        Assert.assertEquals(int1,response.getStatusCode());
    }

    // Verify that every object in the response JSON contains the given field
    @And("every element has {string}")
    public void everyElementHas(String fields) {
        List<Map<String,Object>> products = response.jsonPath().getList("$");
        for (Map<String,Object> product : products)
        {
            softAssert.assertThat(product.containsKey(fields)).isTrue();
            softAssert.assertAll();
        }
    }
    // Validate that the total number of products returned in the response matches the expected value
    @And("The number of the products is {int}")
    public void theNumberOfTheProductsIs(int productsNumber) {
        List<Map<String,Object>> products = response.jsonPath().getList("$");
        softAssert.assertThat(products.size()).isEqualTo(productsNumber);
        softAssert.assertAll();
    }


    //TODO : Steps for getting a single product by product ID

    // Send a GET request for a specific product by providing its productId in the path parameter
    // Then extract the actual productId from the API response to validate it later
    @Given("productId for certain product is {string} when using {string}")
    public void productIdForCertainProductIsWhenUsing(String productId, String resource) throws IOException {
        base_url_and_query_parameters().pathParam("productId",productId);
        userCallsUsingHttpRequest(resource, "get");
        actualProductId = getJsonPath(response,"id");
    }

    // Verify that the productId sent in the request matches the id received in the API response
    @And("Verify that the productId {string} that was sent in request is the same as response id")
    public void verifyThatTheProductIdThatWasSentInRequestIsTheSameAsResponseId(String productId) {
        softAssert.assertThat(productId).isEqualTo(actualProductId);
        softAssert.assertAll();
    }


    // Validate that the given boolean field ("inStock") in the response is true
    @And("{string} field is true")
    public void fieldIsTrue(String inStock) {
        Boolean value = Boolean.valueOf(getJsonPath(response,inStock));
        softAssert.assertThat(value).isTrue();
        System.out.println("value is : "+ value);
    }


}


