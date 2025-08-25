Feature: Validating Order APIs
  @CreateNewOrder
  Scenario: Validating create a new order
    Given Base URL, payload and headers
    When User call "createOrderAPI" using "post" method
    Then The API call should be success with status code 201
    And created field should be true
    And orderId should have a value

  Scenario: Get all orders
    Given Base and access token
    When User call "getAllOrdersAPI" using "get" method
    Then The API call should be success with status code 200
    And the response id should matches the id of the created order
    And the response itemId matches the actual itemId
    And the customer name is correct
    And the comment is correct

  Scenario: Get a single product
    Given Base and access token and order id
    When User call "getUpdateAndDeleteSingleOrdersAPI" using "get" method
    Then The API call should be success with status code 200
    And the response orderId should matches the orderId of the created order
    And the response itemId for the order matches the actual itemId

  Scenario: Update an Order
    Given Base and access token and order id
    When User call "getUpdateAndDeleteSingleOrdersAPI" using "patch" method
    Then The API call should be success with status code 204

  Scenario: Delete an Order
    Given Base and access token and order id
    When User call "getUpdateAndDeleteSingleOrdersAPI" using "delete" method
    Then The API call should be success with status code 204







