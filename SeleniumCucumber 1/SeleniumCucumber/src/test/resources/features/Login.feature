@Test1
Feature: login functionality

#  Scenario Outline: 01 user can check the login functionality
#    Given user launches the browser
#    When user navigates to "<url>"
#    Then user verifies the welcome page
#    And user enter the "<username>" and "<password>"
#    When user click the submit button
#    Then user verifies the logged in successfully page
#    Examples:
#      | url |  | username |  | password |
#      | Url |  | Username |  | Password |

  @Demo
  Scenario Outline: launch and home page validation, Signup and Account Creation
    Given user launch the browser
    When user navigates to to "<Url1>"
    Then user verifies the home page
    And user verify the home page
    And user click the signup or login button
    And user enters the "<Name>" and "<Email>"
    And user click on the signup button
    And user select the title radio button
    And user enters the "<password>"
    And user select the date of birth
    And user click the check box
    And user enter the "<firstname>","<lastname>","<address>","<state>","<city>","<zipcode>"
    And user enter the "<mobilenumber">
    When user click the create account button
    Then user validate the account created message
    And user click the continue button
    Then user verifies the username is displayed
    Examples:
      | Url1 |  | Name |  | Email |  | password |  | firstname |  | lastname |  | address |  | state |  | city |  | zipcode |  | mobilenumber |
      | Url1 |  | Name |  | Email |  | password |  | firstname |  | lastname |  | address |  | state |  | city |  | zipcode |  | mobilenumber |





