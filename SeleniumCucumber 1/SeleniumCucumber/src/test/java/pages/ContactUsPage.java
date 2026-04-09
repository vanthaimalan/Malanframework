package pages;

import basePage.BasePage;
import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ContactUsPage extends BasePage {
    public ContactUsPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(BasePage.driver, this);
    }


    @FindBy(xpath = "//a[.=' Contact us']")
    protected WebElement lnkContactUs;

    @FindBy(xpath = "(//div[contains (text(), 'Success!')])[1]")
    protected WebElement msgTxtSuccessful;

    @FindBy(xpath = "//input[@placeholder='Name']")
    protected WebElement txtFeldName;

    @FindBy(xpath = "//input[@placeholder='Email']")
    protected WebElement txtFeldEmail;

    @FindBy(xpath = "//input[@placeholder='Subject']")
    protected WebElement txtFeldSubject;

    @FindBy(xpath = "//input[@type='submit']")
    protected WebElement btnSubmit;

    public boolean verifyMsgTxtSuccessful() {

        Alert alert = driver.switchTo().alert();
        alert.accept();

        waitForElementVisible(msgTxtSuccessful);

        return verifyElement(msgTxtSuccessful);
    }

    public void clkLnkContactUs() {
        waitForElementClickable(lnkContactUs);
        jsClick(lnkContactUs);
    }

    public void enterTxtFeldName(String strName) {
        waitForElementClickable(txtFeldName);
        enterValue(txtFeldName, strName);
    }

    public void enterTxtFeldEmail(String strEmail) {
        waitForElementClickable(txtFeldEmail);
        enterValue(txtFeldEmail, strEmail);
    }

    public void enterTxtFeldSubject(String strSubject) {
        waitForElementClickable(txtFeldSubject);
        enterValue(txtFeldSubject, strSubject);
    }


    public void clkBtnSubmit() {
        waitForElementClickable(btnSubmit);
        click(btnSubmit);

    }
}
