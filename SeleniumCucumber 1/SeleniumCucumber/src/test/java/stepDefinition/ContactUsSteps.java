package stepDefinition;

import basePage.BasePage;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.json.JSONObject;
import org.testng.Assert;
import pages.ContactUsPage;

public class ContactUsSteps extends BasePage {
    ContactUsPage contactUsPage = new ContactUsPage(driver);

    @And("the user navigate to contact us")
    public void theUserNavigateToContactUs() {
        contactUsPage.clkLnkContactUs();
    }

    @And("the user enter {string},{string},{string}")
    public void theUserEnter(String arg0, String arg1, String arg2) {
        JSONObject data = getData("src/test/java/testData/testdata.json");
        String name = data.getString("name");
        String email = data.getString("email");
        String subject = data.getString("subject");
        contactUsPage.enterTxtFeldName(name);
        contactUsPage.enterTxtFeldEmail(email);
        contactUsPage.enterTxtFeldSubject(subject);
    }

    @When("the user click the submit button")
    public void theUserClickTheSubmitButton() {
        contactUsPage.clkBtnSubmit();
    }

    @Then("user validate the success message")
    public void userValidateTheSuccessMessage() {
        Assert.assertTrue(contactUsPage.verifyMsgTxtSuccessful());
    }
}
