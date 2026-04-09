package pages;

import basePage.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import java.util.Random;

public class HomePage extends BasePage {

    public HomePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(BasePage.driver, this);
    }
    Random random = new Random();



    @FindBy(xpath = "//a[text()=' Home']")
    protected WebElement iconHome;

    @FindBy(xpath = "//img[@alt='Website for automation practice']")
    protected WebElement txtAutomationPractice;

    @FindBy(xpath = "//a[.=' Signup / Login']")
    protected WebElement lnkSignupOrLogin;

    @FindBy(xpath = "//input[@data-qa='signup-name']")
    protected WebElement txtfeldName;

    @FindBy(xpath = "//input[@data-qa='signup-email']")
    protected WebElement txtFeldEmailId;

    @FindBy(xpath = "//button[text()='Signup']")
    protected WebElement btnSignUp;

    @FindBy(xpath = "//input[@value='Mr']")
    protected WebElement radioBtn;

    @FindBy(xpath = "//input[@id='password']")
    protected WebElement txtFeldPwd;

    @FindBy(xpath = "//select[@id='days']")
    protected WebElement drpDwnDays;

    @FindBy(xpath = "//select[@id='months']")
    protected WebElement drpDwnMonths;

    @FindBy(xpath = "//select[@id='years']")
    protected WebElement drpDwnYears;

    @FindBy(xpath = "//input[@id='newsletter']")
    protected WebElement chckBox1;

    @FindBy(xpath = "//input[@id='optin']")
    protected WebElement chckBox2;

    @FindBy(xpath = "//input[@id='first_name']")
    protected WebElement txtFeldFirstName;

    @FindBy(xpath = "//input[@id='last_name']")
    protected WebElement txtFeldLastName;

    @FindBy(xpath = "//input[@id='address1']")
    protected WebElement txtFeldAddress1;

    @FindBy(xpath = "//input[@id='state']")
    protected WebElement txtFeldState;

    @FindBy(xpath = "//input[@id='city']")
    protected WebElement txtFeldCity;

    @FindBy(xpath = "//input[@id='zipcode']")
    protected WebElement txtFeldZipCode;

    @FindBy(xpath = "//input[@id='mobile_number']")
    protected WebElement feldMobileNumber;

    @FindBy(xpath = "//button[.='Create Account']")
    protected WebElement btncreateAccount;

    @FindBy(xpath = "//b[.='Account Created!']")
    protected WebElement txtAccountCreated;

    @FindBy(xpath = "//a[text()='Continue']")
    protected WebElement btnContinue;

    @FindBy(xpath = "//a[contains(text(),'Logged in as')]")
    protected WebElement txtAccountHolderName;

    public boolean verifyTxtAutomationPractice() {
        waitForElementVisible(txtAutomationPractice);
        return verifyElement(txtAutomationPractice);
    }

    public boolean VerifyIconHome() {
        waitForElementVisible(iconHome);
        return verifyElement(iconHome);
    }

    public void ClklnkSignupOrLogin(){
        waitForElementClickable(lnkSignupOrLogin);
        jsClick(lnkSignupOrLogin);
    }

    public void enterTxtFeldName(String strName) {
        waitForElementVisible(txtfeldName);
        enterValue(txtfeldName, strName);
    }

    public void entertxtFeldEmailId(String strEmailId) {
        waitForElementVisible(txtFeldEmailId);
        enterValue(txtFeldEmailId, strEmailId);
    }

    public void clkBtnSignUp() {
        jsScrollIntoElement(btnSignUp);
        waitForElementVisible(btnSignUp);
        click(btnSignUp);
    }

    public void clkRadioBtn() {
        waitForElementVisible(radioBtn);
        click(radioBtn);
    }

    public void enterTxtFeldPwd(String strPwd) {
        waitForElementVisible(txtFeldPwd);
        enterValue(txtFeldPwd, strPwd);
    }

    public void clkDrpDwnDays() {
        waitForElementVisible(drpDwnDays);
        click(drpDwnDays);
        selectByIndex(drpDwnDays, 8);
    }

    public void clkDrpDwnMonths() {
        waitForElementVisible(drpDwnMonths);
        click(drpDwnMonths);
        selectByIndex(drpDwnMonths, 10);
    }

    public void clkDrpDwnyears() {
        waitForElementVisible(drpDwnYears);
        click(drpDwnYears);
        selectByValue(drpDwnYears, "1999");
    }

    public void clkChckBox1() {
        waitForElementVisible(chckBox1);
        click(chckBox1);
    }

    public void clkChckBox2() {
        waitForElementVisible(chckBox2);
        click(chckBox2);
        scrollDown();
    }

    public void enterTxtFeldFirstName(String strFirstName) {
//        jsScrollIntoElement(txtFeldFirstName);
        waitForElementVisible(txtFeldFirstName);
        enterValue(txtFeldFirstName, strFirstName);
    }

    public void enterTxtFeldLastName(String strLastName) {
//        jsScrollIntoElement(txtFeldFirstName);
       waitForElementVisible(txtFeldLastName);
        enterValue(txtFeldLastName, strLastName);
    }

    public void enterTxtFeldAddress1(String strAddress1) {
        waitForElementVisible(txtFeldAddress1);
        enterValue(txtFeldAddress1, strAddress1);
    }

    public void enterTxtFeldState(String strState) {
        waitForElementVisible(txtFeldState);
        enterValue(txtFeldState, strState);

    }

    public void enterTxtFeldCity(String strCity) {
        waitForElementVisible(txtFeldCity);
        enterValue(txtFeldCity, strCity);
    }

    public void enterTxtFeldZipCode(String strZipCode) {
        waitForElementVisible(txtFeldZipCode);
        enterValue(txtFeldZipCode, strZipCode);

    }

    public void enterfeldMobileNumber(String strMobileNumber) {
        waitForElementVisible(feldMobileNumber);
        enterValue(feldMobileNumber, strMobileNumber);
    }

    public void clkBtnCreateAccount() {
        waitForElementVisible(btncreateAccount);
        click(btncreateAccount);
    }

    public boolean verifyTxtAccountCreated() {
        waitForElementVisible(txtAccountCreated);
        return verifyElement(txtAccountCreated);
    }

    public void clkBtnContinue() {
        waitForElementVisible(btnContinue);
        click(btnContinue);
    }


    public String verifyTxtAccountHolderName() {
        waitForElementVisible(txtAccountHolderName);
        return txtAccountHolderName.getText();
    }
}
