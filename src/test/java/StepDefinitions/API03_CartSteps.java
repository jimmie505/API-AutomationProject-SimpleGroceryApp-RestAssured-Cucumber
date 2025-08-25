package StepDefinitions;

import Pojo.GetCart;
import io.cucumber.java.en.And;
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

import static io.restassured.RestAssured.given;

public class API03_CartSteps extends Utils {
    Response response;
    RequestSpecification request;
    static String cartID;
    TestDataBuild data = new TestDataBuild();
    static int responseProductId;
    static long itemId;



    @Given("base URL")
    public RequestSpecification base_url() throws IOException {
        // Write code here that turns the phrase above into concrete actions
      return   request = given().spec(requestSpecs());
    }

    @When("user calls the {string} using {string} method")
    public void user_calls_the_using_method(String resource, String method) throws IllegalAccessException {
        // Write code here that turns the phrase above into concrete actions
        APIResource apiResource = APIResource.valueOf(resource);

        // Handle HTTP method dynamically
        switch (method.toLowerCase()){
            case "get" :
                response = request.when().get(apiResource.getResource());
                break;
            case "post" :
                response = request.when().post(apiResource.getResource());
                break;
            case "delete":
                response = request.when().delete(apiResource.getResource());
                break;
            default:
                throw new IllegalAccessException("unsupported method : " + method);
        }

        // Extract and preserve values from the response
        extractAndPreserveValues(response);
    }

    /**
     * Extract cartId and itemId from the API response.
     * Preserve previous values if new response does not provide them (null).
     */
    public void extractAndPreserveValues(Response response){
        String tempCart = getJsonPath(response,"cartId");
        String tempItemId = getJsonPath(response,"itemId");
        if (tempCart!=null)
        {
            cartID = tempCart;
        }
        if (tempItemId != null)
        {
            itemId = Long.parseLong(tempItemId);
        }
    }

    @Then("the API is success with status {int}")
    public void the_api_is_success_with_status(int statusCode) {
        // Write code here that turns the phrase above into concrete actions
        Assert.assertEquals(statusCode,this.response.getStatusCode());
    }

    @And("{string} is true")
    public void isTrue(String created) {
       boolean value = Boolean.valueOf(getJsonPath(response,created));
       Assert.assertTrue(value);

    }

    @Given("base URL and the addToCart payload")
    public void baseURLAndTheAddToCartPayload() throws IOException {
        System.out.println("Cart IDD ::: "+ cartID);
       request= base_url().body(data.addItemToCartPayload("1225")).pathParam("cartId",cartID);
    }


    @Given("Base url and cartId")
    public void baseUrlAndCartId() throws IOException {
        System.out.println("Cart IDD22 ::: "+ cartID);
        request = base_url().pathParam("cartId",cartID);
    }


    @And("the productId of the first item should be {int}")
    public void theProductIdOfTheFirstItemShouldBe(int productID) {
        GetCart gc = response.as(GetCart.class);
        responseProductId = gc.getItems().get(0).getProductId();
        System.out.println("dshfds>> : " + responseProductId);
        Assert.assertEquals(responseProductId,productID);
    }


    @And("the id of the first item should not be null")
    public void theIdOfTheFirstItemShouldNotBeNull() {
        GetCart gc = response.as(GetCart.class);
        long responseId = gc.getItems().get(0).getId();
        Assert.assertNotNull("the response Id is null !!!",responseId);
    }


    @Given("Base url and cartId and ItemId")
    public void baseUrlAndCartIdAndItemId() throws IOException {
        System.out.println("respose product idddddd : "+responseProductId);
        System.out.println("itemiddddd : " + itemId);
        System.out.println("cartiddddssss : " + cartID);
        request = given().spec(requestSpecs()).body(data.updateCartItemPayload(responseProductId,itemId,9))
                .pathParam("cartId",cartID).pathParam("itemId",itemId);
    }

    @When("user calls the {string} using the {string} method")
    public void userCallsTheUsingTheMethod(String resource, String method) {
        APIResource apiResource = APIResource.valueOf(resource);
        if (method.equalsIgnoreCase("patch"))
        response = request.when().patch(apiResource.getResource());
        else if (method.equalsIgnoreCase("put"))
            response = request.when().put(apiResource.getResource());
        else
            response = request.when().delete(apiResource.getResource());



    }


    @Given("Base url, cartId, ItemId and replace product payload with new product id: {int}")
    public void baseUrlCartIdItemIdAndReplaceProductPayloadWithNewProductId(int prodID) throws IOException {
        request = given().spec(requestSpecs()).body(data.replaceDeleteCartItemPayload(prodID,5))
                .pathParam("cartId",cartID).pathParam("itemId",itemId);
    }
}
