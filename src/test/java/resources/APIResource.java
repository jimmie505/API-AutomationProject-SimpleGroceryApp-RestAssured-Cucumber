package resources;

public enum APIResource {
    getAllProductsAPI("/products"),
    getOneProduct("/products/{productId}"),
    registerNewClient("/api-clients"),
    createNewCartAPI("/carts"),
    addItemToCart("/carts/{cartId}/items"),
    getCart("/carts/{cartId}"),
    getCartItems("/carts/{cartId}/items"),
    updateCartItem("/carts/{cartId}/items/{itemId}"),
    replaceUpdateDeleteCartItem("/carts/{cartId}/items/{itemId}"),
    createOrderAPI("/orders"),
    getAllOrdersAPI("/orders"),
    getUpdateAndDeleteSingleOrdersAPI("/orders/{orderId}");


    String resource;

    APIResource(String resource) {
        this.resource=resource;
    }
    public String getResource(){
        return resource;
    }
}
