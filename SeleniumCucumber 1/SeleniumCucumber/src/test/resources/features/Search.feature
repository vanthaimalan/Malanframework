@Test2
Feature: search functionality

  @search
  Scenario Outline: user search the product functionality
    Given the user launches the browser
    And the user navigates to "<Url1>"
    And the user logs in using "<username>" and "<password>"
    And the user navigates to the Products section
    And the user searches for the "<product>"
    And the user add the product to the cart
    When the user navigate to the view cart
    Then the user validates the added cart products
    When the user remove one product
    Then the user validate the updated product in the cart
    And the user navigate products again
    When the user navigate to the view product
    Then the user validate the product name price and availability

    Examples:
      | Url1 |  | username |  | password |  | product |
      | Url1 |  | username |  | password |  | product |