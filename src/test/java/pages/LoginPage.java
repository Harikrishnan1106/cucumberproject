package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class LoginPage {
    WebDriver driver;
    WebDriverWait wait;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    private By logo = By.xpath("//*[@alt=\"Tricentis Demo Web Shop\"]");
    private By loginButton = By.linkText("Log in");
    private By emailField = By.name("Email");
    private By passwordField = By.id("Password");
    private By loginSubmitBtn = By.xpath("//input[@id='Password']//following::input[3]");
    private By emailHeader = By.xpath("//div[@class='header-links']/ul/li[1]/a");
    private By loginErrorMsg = By.xpath("//div[@class='validation-summary-errors']/span");

    public WebElement waitTillLogoVisible() {
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(logo));
    }

    public void clickLoginHomeScreen() {
        driver.findElement(loginButton).click();
    }

    public WebElement waitTillEmailVisible() {
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(emailField));
    }

    public void enterEmail(String email) {
        driver.findElement(emailField).clear();
        driver.findElement(emailField).sendKeys(email);
    }

    public void enterPassword(String password) {
        driver.findElement(passwordField).clear();
        driver.findElement(passwordField).sendKeys(password);
    }

    public void clickLogin() {
        driver.findElement(loginSubmitBtn).click();
    }

    public void isEmailDisplayed(String email) {
        try {
            wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.visibilityOfElementLocated(emailHeader));

            String emailText = driver.findElement(emailHeader).getText();
            if (emailText.equals(email)) {
                System.out.println("Email Value as expected with given email" + email);
            } else {
                System.out
                        .println("Email is different. Actual Email Id is " + emailText + " Expected Email is " + email);
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void verifyLoginErrorMsg() {
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(loginErrorMsg));
        String errorText = driver.findElement(loginErrorMsg).getText();
        String expErrorMsg = "Login was unsuccessful. Please correct the errors and try again.";
        Assert.assertEquals(errorText, expErrorMsg);
    }
}
