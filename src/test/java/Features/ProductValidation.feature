Feature: Validating product API
  @GetAllProduct
  Scenario: Verify getting all products using get all products API
    Given Base url and query parameters
    When User calls "getAllProductsAPI" using "Get" http request
    Then The API call is success with status 200
    And The number of the products is 20
    And every element has "name"
    And every element has "id"
    And every element has "category"
    And every element has "inStock"

    @GetSingleProduct
    Scenario: Verify getting single product
      Given productId for certain product is "1225" when using "getOneProduct"
      When User calls "getOneProduct" using "Get" http request
      Then The API call is success with status 200
      And "inStock" field is true
      And Verify that the productId "1225" that was sent in request is the same as response id





