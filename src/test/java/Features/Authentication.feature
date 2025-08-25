Feature: Validating authentication API
  @CreateNewAccount
  Scenario Outline: Verifying the login functionality
    Given Registration payload "<clientName>" and client Email
    When User calls the "registerNewClient" using Post http request
    Then The API call is success with status equal 201
    Examples:
    | clientName|
    | Tester1    |
    #| Tester2    |