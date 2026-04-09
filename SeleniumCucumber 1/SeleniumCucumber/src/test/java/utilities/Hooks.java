//package utilities;
//
//import basePage.BasePage;
//import io.cucumber.java.After;
//import io.cucumber.java.Before;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.chrome.ChromeOptions;
//
//import java.util.HashMap;
//
//public class Hooks extends BasePage {
//
//    @Before
//    public void BrowserDriver()
//    {
//        ChromeOptions options = new ChromeOptions();
//
//        // Disable password manager & alerts
//        HashMap<String, Object> prefs = new HashMap<>();
//        prefs.put("credentials_enable_service", false);
//        prefs.put("profile.password_manager_enabled", false);
//        prefs.put("profile.password_manager_leak_detection", false);
//
//        options.setExperimentalOption("prefs", prefs);
//
//        // Extra safety args
//        options.addArguments("--disable-notifications");
//        options.addArguments("--disable-infobars");
//        driver = new ChromeDriver(options);
//    }
//
//    @After
//    public void close(){
//
//        driver.close();
//    }
//}


package utilities;

import basePage.BasePage;
import io.cucumber.java.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.io.IOException;
import java.util.HashMap;

public class Hooks extends BasePage {
    @Before
    public void BrowserDriver() {


        ChromeOptions options = new ChromeOptions();

        HashMap<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        prefs.put("profile.password_manager_leak_detection", false);

        options.setExperimentalOption("prefs", prefs);

        options.addArguments("--disable-notifications");
        options.addArguments("--disable-infobars");

        driver = new ChromeDriver(options);

    }

    @After
    public void close()  {
        driver.quit();
    }
}


