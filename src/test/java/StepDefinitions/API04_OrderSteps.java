package StepDefinitions;

import Pojo.GetAllOrder;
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
import java.util.Arrays;
import java.util.List;

import static io.restassured.RestAssured.*;

public class API04_OrderSteps extends Utils {
    TestDataBuild data = new TestDataBuild();
    RequestSpecification request;
    Response response;
    static String orderId;
    List<GetAllOrder> getAllOrder;
    GetAllOrder getSingleOrder;


    @Given("Base URL, payload and headers")
    public void base_url_payload_and_headers() throws IOException {
        // Write code here that turns the phrase above into concrete actions
        System.out.println("cartId from Orders : " + API03_CartSteps.cartID);
        System.out.println("token from Orders : " + API01_AuthenticationSteps.token);
        request = given().spec(requestSpecs()).body(data.createNewOrderPayload(API03_CartSteps.cartID,getJsonData("name"), getJsonData("comment")))
                .header("Authorization", API01_AuthenticationSteps.token);
    }

    @When("User call {string} using {string} method")
    public void userCallUsingMethod(String resource, String method) throws IllegalAccessException {
        APIResource apiResource = APIResource.valueOf(resource);
        switch (method.toLowerCase()){
            case "get" :
                response = request.get(apiResource.getResource());
                break;
            case "post":
                response = request.post(apiResource.getResource());
                break;
            case "patch":
                response = request.patch(apiResource.getResource());
                break;
            case "delete":
                response = request.delete(apiResource.getResource());
                break;
            default:
                throw new IllegalAccessException("Unsupported method : " + method);
        }
    }

    @Then("The API call should be success with status code {int}")
    public void the_api_call_should_be_success_with_status_code(int statusCode) {
        // Write code here that turns the phrase above into concrete actions
        Assert.assertEquals(statusCode, this.response.getStatusCode());
    }

    @Then("created field should be true")
    public void created_field_should_be_true() {
        // Write code here that turns the phrase above into concrete actions
        Boolean value = Boolean.valueOf(getJsonPath(response, "created"));
        Assert.assertTrue(value);
    }

    @Then("orderId should have a value")
    public void order_id_should_have_a_value() {
        // Write code here that turns the phrase above into concrete actions
        orderId = getJsonPath(response, "orderId");
        Assert.assertNotNull(orderId);
    }

    @Given("Base and access token")
    public void baseAndAccessToken() throws IOException {
        request = given().spec(requestSpecs())
                .header("Authorization", API01_AuthenticationSteps.token);
    }


    @And("the response id should matches the id of the created order")
    public void theResponseIdShouldMatchesTheIdOfTheCreatedOrder() {
        System.out.println("order id from creating order : " + orderId);
        getAllOrder = Arrays.asList(response.as(GetAllOrder[].class));
        boolean found = false;

        for (int i = 0 ;i< getAllOrder.size();i++){
           String id = getAllOrder.get(i).getId();
           if (id.equals(orderId))
               found = true;
           break;
        }
        System.out.println("this is extractionnnnn >>>> "+getAllOrder.get(0).getId());
        Assert.assertTrue("Order with ID " + orderId + "  not found in response",found);
    }

    @And("the customer name is correct")
    public void theCustomerNameIsCorrect() {
        String rerCstName = getJsonData("name");
        boolean found = false;
        for (int i = 0 ;i< getAllOrder.size();i++){
            String cstName = getAllOrder.get(i).getCustomerName();
            if (cstName.equals(rerCstName)){
                found = true;
                System.out.println(cstName);
                break;
            }
        }
        Assert.assertTrue(found);
    }

    @And("the comment is correct")
    public void theCommentIsCorrect() {
        String reqComment = getJsonData("comment");
        boolean found = false;
        for (int i = 0 ;i< getAllOrder.size();i++){
            String comment = getAllOrder.get(i).getComment();
            if (comment.equals(reqComment)){
                found = true;
                System.out.println(comment);
                break;
            }
        }
        Assert.assertTrue(found);
    }

    @And("the response itemId matches the actual itemId")
    public void theResponseItemIdMatchesTheActualItemId() {
       long resItemID = getAllOrder.get(0).getItems().get(0).getId();
        System.out.println("desperate me >> " + resItemID);
        System.out.println("real me >> " + API03_CartSteps.itemId);
       Assert.assertEquals(API03_CartSteps.itemId,resItemID);
    }

    @Given("Base and access token and order id")
    public void baseAndAccessTokenAndOrderId() throws IOException {
     request =  given()
                    .spec(requestSpecs())
                    .header("Authorization",API01_AuthenticationSteps.token)
                    .pathParam("orderId",orderId);
    }

    @And("the response orderId should matches the orderId of the created order")
    public void theResponseOrderIdShouldMatchesTheOrderIdOfTheCreatedOrder() {
         getSingleOrder = response.as(GetAllOrder.class);
        String resOrderId = getSingleOrder.getId();
        System.out.println("global order id : " + orderId);
        System.out.println("response order id : " + resOrderId);
        Assert.assertEquals(orderId,resOrderId);
    }

    @And("the response itemId for the order matches the actual itemId")
    public void theResponseItemIdForTheOrderMatchesTheActualItemId() {
        long resItemID = getSingleOrder.getItems().get(0).getId();
        Assert.assertEquals(API03_CartSteps.itemId,resItemID);
    }


}
