package stepDefinition;

import basePage.BasePage;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.json.JSONObject;
import org.testng.Assert;
import pages.HomePage;
import randomGenerator.RandomGenerator;

import java.util.Random;


public class HomePageSteps extends BasePage {
    String generatedName;
    HomePage homePage = new HomePage(driver);
    RandomGenerator random = new RandomGenerator() ;

    @Given("user launch the browser")
    public void userLaunchTheBrowser() {
        driver.manage().window().maximize();
        System.out.println("launched browser");

    }

    @When("user navigates to to {string}")
    public void userNavigatesToTo(String strUrl1) {
        JSONObject data = getData("src/test/java/testData/testdata.json");
        String url = data.getString("Url1");
        driver.get(url);
    }

    @Then("user verifies the home page")
    public void userVerifiesTheHomePage() {

        Assert.assertTrue(homePage.verifyTxtAutomationPractice());
        Assert.assertTrue(homePage.VerifyIconHome());

    }


    @Given("user verify the home page")
    public void userVerifyTheHomePage() {
        Assert.assertTrue(homePage.verifyTxtAutomationPractice());
        Assert.assertTrue(homePage.VerifyIconHome());

    }

    @And("user click the signup or login button")
    public void userClickTheSignupOrLoginButton() {
        homePage.ClklnkSignupOrLogin();
    }

    @And("user enters the {string} and {string}")
    public void userEntersTheAnd(String strName, String strEmailId) {
//        JSONObject data = getData("src/test/java/testData/testdata.json");
//        String name = data.getString("Name");
//        String emailId = data.getString("EmailId");
        generatedName = random.getName();
        homePage.enterTxtFeldName(generatedName);
        homePage.entertxtFeldEmailId(random.getEmail());
    }

    @And("user click on the signup button")
    public void userClickOnTheSignupButton() {
        homePage.clkBtnSignUp();
    }

    @And("user select the title radio button")
    public void userSelectTheTitleRadioButton() {
        homePage.clkRadioBtn();
    }


    @And("user enters the {string}")
    public void userEntersThe(String strPwd) {
//        JSONObject data = getData("src/test/java/testData/testdata.json");
//        String pwd = data.getString("Password1");
        homePage.enterTxtFeldPwd(random.getPassword());
    }

    @And("user select the date of birth")
    public void userSelectTheDateOfBirth() {
        homePage.clkDrpDwnDays();
        homePage.clkDrpDwnMonths();
        homePage.clkDrpDwnyears();
    }

    @And("user click the check box")
    public void userClickTheCheckBox() {
        homePage.clkChckBox1();
        homePage.clkChckBox2();
    }

    @And("user enter the {string},{string},{string},{string},{string},{string}")
    public void userEnterThe(String StrFirstName, String strLastName, String strAddress1, String strState, String strCity, String strZipCode) {
//        JSONObject data = getData("src/test/java/testData/testdata.json");
//        String fn = data.getString("FirstName");
//        String ln = data.getString("LastName");
//        String address1 = data.getString("Address");
//        String state = data.getString("State");
//        String city = data.getString("City");
//        String zipCode = data.getString("Zipcode");

        homePage.enterTxtFeldFirstName(random.getName());
        homePage.enterTxtFeldLastName(random.getLastName());
        homePage.enterTxtFeldAddress1(random.getAddress());
        homePage.enterTxtFeldState(random.getState());
        homePage.enterTxtFeldCity(random.getCity());
        homePage.enterTxtFeldZipCode(random.getZipCode());
    }


    @And("user enter the {string}>")
    public void userEnterThe(String strMobileNumber) {
//        JSONObject data = getData("src/test/java/testData/testdata.json");
//        String mobileNumber = data.getString("Mobileno");
        homePage.enterfeldMobileNumber(random.getMobileNumber());
    }

    @When("user click the create account button")
    public void userClickTheCreateAccountButton() {
        homePage.clkBtnCreateAccount();
    }

    @Then("user validate the account created message")
    public void userValidateTheAccountCreatedMessage() {
        Assert.assertTrue(homePage.verifyTxtAccountCreated());
    }


    @And("user click the continue button")
    public void userClickTheContinueButton() {
        homePage.clkBtnContinue();
    }

    @Then("user verifies the username is displayed")
    public void userVerifiesTheUsernameIsDisplayed() {
//        Assert.assertTrue(homePage.verifyTxtAccountHolderName());
        String actualText = homePage.verifyTxtAccountHolderName();
        Assert.assertTrue(actualText.contains(generatedName));
    }
}
