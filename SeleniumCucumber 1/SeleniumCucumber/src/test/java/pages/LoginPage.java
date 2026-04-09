package pages;

import basePage.BasePage;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class LoginPage extends BasePage {

    public LoginPage() {

        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//img[@alt='Practice Test Automation']")
    protected WebElement txtAutomationPratice;

    @FindBy(id = "username")
    protected WebElement txtFieldUserName;

    @FindBy(id="password")
    protected WebElement txtFieldPassword;

    @FindBy(id="submit")
    protected WebElement btnSubmit;

    @FindBy(xpath = "//strong[contains(text(), 'Congratulations')]")
    protected WebElement txtLoggedInSuccessfully;

    public void clickOnTheBtnSubmit(){
        waitForElementVisible(btnSubmit);
        jsClick(btnSubmit);


    }
    public void enterUserName(String strUserName) throws InterruptedException {
       jsScrollIntoElement(txtFieldUserName);
      enterValue(txtFieldUserName, strUserName);
      waitForElementVisible(txtFieldUserName);
    }
    public boolean verifyTxtAutomationPratice(){
      return verifyElement(txtAutomationPratice);

    }

    public void enterPwd(String strPwd){

        enterValue(txtFieldPassword, strPwd);
        waitForElementVisible(txtFieldPassword);

    }


    public void verifyTxtLoggedInSuccessfully() {
      waitForElementVisible(txtLoggedInSuccessfully);
//        System.out.println("verifyElementPresent");
//        return verifyElement(txtLoggedInSuccessfully);

        Assert.assertTrue(BasePage.verifyElement(txtLoggedInSuccessfully));


    }

}
