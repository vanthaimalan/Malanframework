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
import pages.SearchPage;

public class SearchSteps extends BasePage {
    HomePage homePage = new HomePage(driver);
    SearchPage searchPage = new SearchPage(driver);

    @Given("the user launches the browser")
    public void theUserLaunchesTheBrowser() {
        driver.manage().window().maximize();
        System.out.println("launched browser");
    }

    @And("the user navigates to {string}")
    public void theUserNavigatesTo(String strUrl1) {
        JSONObject data = getData("src/test/java/testData/testdata.json");
        String url = data.getString("Url1");
        driver.get(url);
    }

    @When("the user logs in using {string} and {string}")
    public void theUserLogsInUsingAnd(String strEmail, String strPassword) {
        homePage.ClklnkSignupOrLogin();
        JSONObject data = getData("src/test/java/testData/testdata.json");
        String un = data.getString("username");
        String pwd = data.getString("password");

        searchPage.enterTxtFeldEmailAddress(un);
        searchPage.enterTxtFeldPwd(pwd);
        searchPage.clkBtnLogin();
    }

    @And("the user navigates to the Products section")
    public void theUserNavigatesToTheProductsSection() {
        searchPage.clkLnkProducts();

    }

    @And("the user searches for the {string}")
    public void theUserSearchesForThe(String strProduct) {
        JSONObject data = getData("src/test/java/testData/testdata.json");
        String productSearch = data.getString("product");
        searchPage.enterTxtFeldSearch(productSearch);
        searchPage.clkIconSearch();
        searchPage.findAllProduct();
    }

    @And("the user add the product to the cart")
    public void theUserAddTheProductToTheCart() {
        searchPage.clkAddProduct1();
        searchPage.clkBtnContinueShopping();
        searchPage.clkAddProduct2();
    }

    @And("the user navigate to the view cart")
    public void theUserNavigateToTheViewCart() {
        searchPage.clkLnkViewCart();
    }

    @Then("the user validates the added cart products")
    public void theUserValidatesTheAddedCartProducts() {
        Assert.assertTrue(searchPage.verifyCartProduct1());
        Assert.assertTrue(searchPage.verifyCartProduct2());
    }

    @When("the user remove one product")
    public void theUserRemoveOneProduct() {
        searchPage.clkIconRemove();
    }

    @Then("the user validate the updated product in the cart")
    public void theUserValidateTheUpdatedProductInTheCart() {
        Assert.assertTrue(searchPage.verifyCartProduct2());
    }

    @And("the user navigate products again")
    public void theUserNavigateProductsAgain() {
        searchPage.clkLnkProducts();
    }

    @When("the user navigate to the view product")
    public void theUserNavigateToTheViewProduct() {
        searchPage.clkLnkViewProduct();
    }

    @Then("the user validate the product name price and availability")
    public void theUserValidateTheProductNamePriceAndAvailability() {
        Assert.assertTrue(searchPage.verifyProductName());
        Assert.assertTrue(searchPage.verifyProductPrice());
        Assert.assertTrue(searchPage.verifyProductAvailability());

    }
}
