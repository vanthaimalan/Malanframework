package stepDefinition;

import basePage.BasePage;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.json.JSONObject;
import pages.LoginPage;




public class LoginSteps extends BasePage {
    LoginPage loginPage;
    JSONObject data;

    @Given("user launches the browser")
    public void userLaunchesTheBrowser() {
        driver.manage().window().maximize();
        System.out.println("launched browser");

    }

    @When("user navigates to url")
    public void userNavigatesToUrl() {
        driver.get("https://practicetestautomation.com/practice-test-login/");
    }

    @Then("user verifies the welcome page")
    public void userVerifiesTheWelcomePage() {
        loginPage = new LoginPage();
        loginPage.verifyTxtAutomationPratice();
    }


    @When("user enter the {string} and {string}")
    public void userEnterTheAnd(String strUserName, String strPwd) throws InterruptedException {
        JSONObject data = getData("src/test/java/testData/testdata.json");
        String username = data.getString("Username");
        String password = data.getString("Password");

        loginPage.enterUserName(username);
        loginPage.enterPwd(password);
    }

    @When("user click the submit button")
    public void userClickTheSubmitButton() {
        loginPage.clickOnTheBtnSubmit();

    }

    @Then("user verifies the logged in successfully page")
    public void userVerifiesTheLoggedInSuccessfullyPage() {
        loginPage.verifyTxtLoggedInSuccessfully();
    }

    @When("user navigates to {string}")
    public void userNavigatesTo(String strUrl) {

        JSONObject data = getData("src/test/java/testData/testdata.json");
        String url = data.getString("Url");
        System.out.println(url);
        driver.get(url);
    }


}



