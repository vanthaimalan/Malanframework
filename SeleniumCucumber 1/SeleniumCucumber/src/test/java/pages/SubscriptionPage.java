package pages;

import basePage.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SubscriptionPage extends BasePage {
    public SubscriptionPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(BasePage.driver, this);
    }

    @FindBy(xpath = "//input[@id='susbscribe_email']")
    protected WebElement txtFeldYourEmailAddress;

    @FindBy(xpath = "//button[@id='subscribe']")
    protected WebElement btnArrow;

    public void enterTxtFeldYourEmailAddress(String strEmail){
        waitForElementClickable(txtFeldYourEmailAddress);
        enterValue(txtFeldYourEmailAddress, strEmail);
    }

    public void clkBtnArrow(){
        waitForElementClickable(btnArrow);
        jsClick(btnArrow);
    }
}
