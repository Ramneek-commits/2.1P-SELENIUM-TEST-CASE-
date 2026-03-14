package sit707_week2;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * This class demonstrates Selenium locator APIs to identify HTML elements.
 * 
 * @author Ahsan Habib
 */
public class SeleniumOperations {

    public static void sleep(int sec) {
        try {
            Thread.sleep(sec * 1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    // =========================
    // 1. OFFICEWORKS METHOD
    // =========================
    public static void officeworks_registration_page(String url) {

        // CHANGE THIS TO YOUR REAL CHROMEDRIVER PATH
        System.setProperty("webdriver.chrome.driver",
                "C:\\chromedriver\\chromedriver.exe");

        System.out.println("Fire up chrome browser.");
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        System.out.println("Driver info: " + driver);

        WebDriverWait wait = new WebDriverWait(driver, 20);

        try {
            driver.get(url);

            WebElement firstname = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("firstname")));
            firstname.clear();
            firstname.sendKeys("Ahsan");
            System.out.println("First name entered.");

            WebElement lastname = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("lastname")));
            lastname.clear();
            lastname.sendKeys("Singh");
            System.out.println("Last name entered.");

            WebElement phone = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("phoneNumber")));
            phone.clear();
            phone.sendKeys("0412345678");
            System.out.println("Phone entered.");

            WebElement email = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("email")));
            email.clear();
            email.sendKeys("ramneek.test333.02@example.com");
            System.out.println("Email entered.");

            // Weak password on purpose so account is NOT created
            WebElement password = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("password")));
            password.clear();
            password.sendKeys("abc");
            System.out.println("Password entered.");

            WebElement confirmPassword = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("confirmPassword")));
            confirmPassword.clear();
            confirmPassword.sendKeys("abc");
            System.out.println("Confirm password entered.");

            // Trigger password validation
            confirmPassword.sendKeys(Keys.TAB);

            sleep(3);

            // Take screenshot
            takeScreenshot(driver, "officeworks_registration.png");
            System.out.println("Officeworks screenshot captured successfully.");

        } catch (Exception e) {
            System.out.println("An error occurred while automating Officeworks page.");
            e.printStackTrace();

            try {
                takeScreenshot(driver, "officeworks_error.png");
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        } finally {
            sleep(2);
            driver.quit();
        }
    }

    // =========================
    // 2. SECOND WEBSITE METHOD
    // =========================
    public static void automationexercise_registration_page(String url) {

        // CHANGE THIS TO YOUR REAL CHROMEDRIVER PATH
        System.setProperty("webdriver.chrome.driver",
                "C:\\chromedriver\\chromedriver.exe");

        System.out.println("Fire up chrome browser for Automation Exercise.");
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        System.out.println("Driver info: " + driver);

        WebDriverWait wait = new WebDriverWait(driver, 20);

        try {
            driver.get(url);

            // Name field
            WebElement nameField = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.name("name")));
            nameField.clear();
            nameField.sendKeys("Ramneek Singh");
            System.out.println("Signup name entered.");

            // Email field
            WebElement emailField = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.xpath("//input[@data-qa='signup-email']")));
            emailField.clear();
            emailField.sendKeys("ramneek.test333.03@example.com");
            System.out.println("Signup email entered.");

            // Signup button
            WebElement signupButton = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath("//button[@data-qa='signup-button']")));
            signupButton.click();
            System.out.println("Signup button clicked.");

            sleep(3);

            // Take screenshot
            takeScreenshot(driver, "automationexercise_registration.png");
            System.out.println("Automation Exercise screenshot captured successfully.");

        } catch (Exception e) {
            System.out.println("An error occurred while automating Automation Exercise page.");
            e.printStackTrace();

            try {
                takeScreenshot(driver, "automationexercise_error.png");
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        } finally {
            sleep(2);
            driver.quit();
        }
    }

    // =========================
    // 3. SCREENSHOT METHOD
    // =========================
    public static void takeScreenshot(WebDriver driver, String fileName) throws IOException {
        File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        File destFile = new File(fileName);
        FileUtils.copyFile(srcFile, destFile);
        System.out.println("Screenshot saved: " + destFile.getAbsolutePath());
    }
}