package pages;

import basePage.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class SearchPage extends BasePage {
    public SearchPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(BasePage.driver, this);
    }

    @FindBy(xpath = "(//input[@placeholder='Email Address'])[1]")
    protected WebElement txtFeldEmailAddress;

    @FindBy(xpath = "//input[@placeholder='Password']")
    protected WebElement txtFeldPwd;

    @FindBy(xpath = "//a[text() =' Products']")
    protected WebElement lnkProducts;

    @FindBy(xpath = "//button[.='Login']")
    protected WebElement btnLogin;

    @FindBy(xpath = "//input[@id='search_product']")
    protected WebElement txtFeldSearch;

    @FindBy(xpath = "//button[@id='submit_search']")
    protected WebElement iconSearch;

    @FindBy(xpath = "//div[@class='features_items']")
    protected List<WebElement> allTshirtProducts;

    @FindBy(xpath = "(//a[.='Add to cart'])[1]")
    protected WebElement addProduct1;

    @FindBy(xpath = "//button[.='Continue Shopping']")
    protected WebElement btnContinueShopping;

    @FindBy(xpath = "(//a[@class='btn btn-default add-to-cart'])[3]")
    protected WebElement addProduct2;

    @FindBy(xpath = "//u[.='View Cart']")
    protected WebElement lnkViewCart;

    @FindBy(xpath = "//a[.='Men Tshirt']")
    protected WebElement cartProduct1;

    @FindBy(xpath = "//a[.='Pure Cotton V-Neck T-Shirt']")
    protected WebElement cartProduct2;

    @FindBy(xpath = "//a[@data-product-id='2']")
    protected WebElement iconRemove;

    @FindBy(xpath = "(//a[.='View Product'])[1]")
    protected WebElement lnkViewProduct;

    @FindBy(xpath = "//h2[text()='Blue Top']")
    protected WebElement productName;

    @FindBy(xpath = "//span[text()='Rs. 500']")
    protected WebElement productPrice;

    @FindBy(xpath = "//p[text()=' In Stock']")
    protected WebElement productAvailability;


    public void enterTxtFeldEmailAddress(String strEmail1) {
        waitForElementVisible(txtFeldEmailAddress);
        enterValue(txtFeldEmailAddress, strEmail1);
    }

    public void enterTxtFeldPwd(String strPwd) {
        waitForElementVisible(txtFeldPwd);
        enterValue(txtFeldPwd, strPwd);
    }

    public void clkBtnLogin() {
        scrollDown();
        waitForElementVisible(btnLogin);
        click(btnLogin);
    }

    public void clkLnkProducts() {
        waitForElementClickable(lnkProducts);
        jsClick(lnkProducts);
    }

    public void enterTxtFeldSearch(String strProduct) {
        waitForElementVisible(txtFeldSearch);
        enterValue(txtFeldSearch, strProduct);
    }

    public void clkIconSearch() {
        waitForElementVisible(iconSearch);
        jsClick(iconSearch);
    }

    public void findAllProduct() {

        int productCount = allTshirtProducts.size();
        System.out.println("Total products count: " + productCount);

        for (WebElement product : allTshirtProducts) {
            System.out.println(product.getText());
        }
    }

    public void clkAddProduct1() {
        waitForElementClickable(addProduct1);
        jsClick(addProduct1);
    }

    public void clkBtnContinueShopping() {
        waitForElementVisible(btnContinueShopping);
        jsClick(btnContinueShopping);
    }

    public void clkAddProduct2() {
        waitForElementClickable(addProduct2);
        jsClick(addProduct2);
    }

    public void clkLnkViewCart() {
        waitForElementClickable(lnkViewCart);
        jsClick(lnkViewCart);
    }


    public boolean verifyCartProduct1() {
        waitForElementVisible(cartProduct1);

        String productName = cartProduct1.getText();
        System.out.println("Cart Product Name: " + productName);

        return verifyElement(cartProduct1);
    }


    public boolean verifyCartProduct2() {
        waitForElementVisible(cartProduct2);
        String productName = cartProduct2.getText();
        System.out.println("Cart Product Name: " + productName);
        return verifyElement(cartProduct2);
    }

    public void clkIconRemove(){
        waitForElementClickable(iconRemove);
        click(iconRemove);
    }

    public void clkLnkViewProduct(){
        waitForElementClickable(lnkViewProduct);
        click(lnkViewProduct);
    }

    public boolean verifyProductName(){
        waitForElementVisible(productName);
        return verifyElement(productName);
    }

    public boolean verifyProductPrice(){
        waitForElementVisible(productPrice);
        return verifyElement(productPrice);
    }

    public boolean verifyProductAvailability(){
        waitForElementVisible(productAvailability);
        return verifyElement(productAvailability);
    }
}
