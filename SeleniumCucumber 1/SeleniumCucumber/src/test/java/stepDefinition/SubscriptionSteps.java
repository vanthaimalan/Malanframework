package stepDefinition;

import basePage.BasePage;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.json.JSONObject;
import pages.SearchPage;
import pages.SubscriptionPage;

public class SubscriptionSteps extends BasePage {
    SubscriptionPage subscriptionPage = new SubscriptionPage(driver);


    @And("the user navigate to subscription")
    public void theUserNavigateToSubscription() {
        scrollDown();
    }

    @And("the user enter the {string}")
    public void theUserEnterThe(String strEmail) {
        JSONObject data = getData("src/test/java/testData/testdata.json");
        String subscribeEmail = data.getString("Subscription EmailId");
        subscriptionPage.enterTxtFeldYourEmailAddress(subscribeEmail);
    }

    @When("the user click the arrow button")
    public void theUserClickTheArrowButton() {
        subscriptionPage.clkBtnArrow();
    }

    @Then("the user validate the subscription message")
    public void theUserValidateTheSubscriptionMessage() {

    }
}
