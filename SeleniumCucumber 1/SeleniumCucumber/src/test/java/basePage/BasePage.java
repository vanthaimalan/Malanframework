package basePage;

import org.apache.commons.io.FileUtils;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.json.JSONObject;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.FileInputStream;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.Duration;
import java.util.Map;
import java.util.Random;


public class BasePage {

    public static WebDriver driver;
    public static Actions actions;
    public static JSONObject data;


    public static void enterValue(WebElement element, String strValue) {
        try {
            element.sendKeys(strValue);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public static boolean verifyElement(WebElement element) {
        boolean isVerify = false;
        try {
            isVerify = element.isDisplayed();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return isVerify;
    }

    public static void jsScrollIntoElement(WebElement element) {
        JavascriptExecutor executor = (JavascriptExecutor) driver;
        executor.executeScript("arguments[0].scrollIntoView();", element);
        JavascriptExecutor executorTwo = (JavascriptExecutor) driver;
        executorTwo.executeScript("window.scrollBy(0,-245)");
    }


    public void selectByVisibleText(WebElement element, String text) {
        Select select = new Select(element);
        select.selectByVisibleText(text);
    }

    public void selectByValue(WebElement element, String value) {
        Select select = new Select(element);
        select.selectByValue(value);
    }

    public void selectByIndex(WebElement element, int index) {
        Select select = new Select(element);
        select.selectByIndex(index);
    }

    public void mouseHover(WebElement element) {

        actions.moveToElement(element).perform();
    }

    public void rightClick(WebElement element) {
        actions.contextClick(element).perform();
    }

    public void doubleClick(WebElement element) {
        actions.doubleClick(element).perform();
    }

    public void dragAndDrop(WebElement source, WebElement target) {
        actions.dragAndDrop(source, target).perform();
    }

    public void waitForElementVisible(WebElement element) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(element));
    }

    public void waitForElementClickable(WebElement element) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    public void scrollDown() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,500)");
    }

    public void jsClick(WebElement element) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", element);
    }

    public static String getDataByKey(String filePath, String sheetName, String key) {

        try (FileInputStream fis = new FileInputStream(filePath);
             XSSFWorkbook workbook = new XSSFWorkbook(fis)) {

            XSSFSheet sheet = workbook.getSheet(sheetName);

            if (sheet == null) {
                throw new RuntimeException("Sheet not found: " + sheetName);
            }

            for (Row row : sheet) {

                Cell keyCell = row.getCell(0);   // Key column
                Cell valueCell = row.getCell(1); // Value column

                if (keyCell == null || valueCell == null) continue;

                String cellKey = keyCell.toString().trim();

                if (cellKey.equalsIgnoreCase(key.trim())) {
                    return valueCell.toString().trim();
                }
            }

        } catch (Exception e) {
            throw new RuntimeException("Error reading Excel: " + e.getMessage());
        }

        return "";
    }


    public static JSONObject getData(String filePath) {
        try {
            String content = new String(Files.readAllBytes(Paths.get(filePath)));
            return new JSONObject(content);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public void uploadFile(WebElement element, String filePath) {
        File file = new File(filePath);

        if (file.exists()) {
            element.sendKeys(filePath);
        } else {
            System.out.println("File not found: " + filePath);
        }
    }

    public void click(WebElement element) {
        try {
            element.click();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public String captureScreenshot(String testName) throws IOException {
        TakesScreenshot ts = (TakesScreenshot) driver;
        File source = ts.getScreenshotAs(OutputType.FILE);

        String path = "screenshots/" + testName + ".png";
        File dest = new File(path);

        FileUtils.copyFile(source, dest);

        return path;
    }


}


