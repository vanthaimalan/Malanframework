@Test4
Feature: Contact Us functionality

  Scenario Outline: user can navigate the contact us functionality
    Given the user launches the browser
    And the user navigates to "<Url1>"
    And the user navigate to contact us
    And the user enter "<Name>","<Email>","<subject>"
    When the user click the submit button
    Then user validate the success message
    Examples:
      | Url1 |  | Name |  | Email |  | subject |
      | Url1 |  | name |  | email |  | subject |