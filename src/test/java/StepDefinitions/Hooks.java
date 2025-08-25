package StepDefinitions;

import io.cucumber.java.Before;

import java.io.IOException;

public class Hooks {
    @Before("@CreateNewCart")
    public void beforeScnario() throws IOException, IllegalAccessException {
        //Code that provides a cart ID

        API03_CartSteps p = new API03_CartSteps();
        if (API03_CartSteps.cartID == null) {
            p.base_url();
            p.user_calls_the_using_method("createNewCartAPI", "post");
        }
    }

    @Before("@CreateNewOrder")
    public void beforeCreateOrder() throws IOException, IllegalAccessException {
        API03_CartSteps c = new API03_CartSteps();
        c.baseURLAndTheAddToCartPayload();
        c.user_calls_the_using_method("addItemToCart","post");
    }
}
