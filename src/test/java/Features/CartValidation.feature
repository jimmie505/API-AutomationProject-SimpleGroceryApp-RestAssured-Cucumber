Feature: Validating Cart API
  @CreateNewCart
  Scenario: Validating create a new cart API
    Given base URL
    When user calls the "createNewCartAPI" using "post" method
    Then the API is success with status 201
    And "created" is true

  @AddItemToCart
  Scenario: Validating adding item to cart
    Given base URL and the addToCart payload
    When user calls the "addItemToCart" using "post" method
    Then the API is success with status 201
    And "created" is true

  @GetCart
  Scenario: Getting a cart
    Given Base url and cartId
    When user calls the "getCart" using "get" method
    Then the API is success with status 200
    And the productId of the first item should be 1225
    And the id of the first item should not be null

  @GetCartItems
  Scenario: Getting cart items
    Given  Base url and cartId
    When user calls the "getCart" using "get" method
    Then the API is success with status 200


  @UpdatedCartItem
  Scenario: Update cart item
    Given Base url and cartId and ItemId
    When user calls the "replaceUpdateDeleteCartItem" using the "patch" method
    Then the API is success with status 204

  @ReplaceCartItem
  Scenario: Replace cart item
    Given Base url, cartId, ItemId and replace product payload with new product id: 1709
    When user calls the "replaceUpdateDeleteCartItem" using the "put" method
    Then the API is success with status 204


 @DeleteCartItem
  Scenario: Delete cart item
    Given Base url, cartId, ItemId and replace product payload with new product id: 1709
    When user calls the "replaceUpdateDeleteCartItem" using the "delete" method
    Then the API is success with status 204







