package resources;

import Pojo.RegisterNewClient;

public class TestDataBuild {

    public RegisterNewClient registerNewClientPayload (String name , String email){

        RegisterNewClient registerNewClient = new RegisterNewClient();
        registerNewClient.setClientEmail(email);
        registerNewClient.setClientName(name);
        return registerNewClient;
    }

    public String addItemToCartPayload(String productID){
        return "{\n" +
                "      \"productId\": "+productID+"\n" +
                "}";
    }

    public String updateCartItemPayload(int prodID, long itemId , int quantity){
        return "{\n" +
                "        \"productId\": "+prodID+",\n" +
                "        \"id\": "+itemId+",\n" +
                "        \"quantity\": "+quantity+"\n" +
                "}";
    }


    public String replaceDeleteCartItemPayload(int prodID, int quantity){
        return "{\n" +
                "    \"productId\":"+prodID+",\n" +
                "    \"quantity\":\""+quantity+"\"\n" +
                "}";
    }

    public String createNewOrderPayload(String cartID, String name,String comment){
        return "{\n" +
                "    \"cartId\": \""+cartID+"\",\n" +
                "    \"customerName\": \""+name+"\",\n" +
                "    \"comment\":\""+comment+"\"\n" +
                "\n" +
                "}";
    }

    public String updateOrderPayload(String customerName, String comment){
        return "{\n" +
                "    \"customerName\": "+customerName+",\n" +
                "    \"comment\":"+comment+"\n" +
                "}";
    }



}
