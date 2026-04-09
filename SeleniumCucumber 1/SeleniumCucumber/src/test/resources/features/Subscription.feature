@Test3
Feature: subscription functionalty

  @subscription
  Scenario Outline: user can navigate the subscription functionality
    Given the user launches the browser
    And the user navigates to "<Url1>"
    And the user navigate to subscription
    And the user enter the "<email>"
    When the user click the arrow button
    Then the user validate the subscription message
    Examples:
      | Url1 | |email|
      | Url1 | | Subscription EmailId    |