package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import utils.CommonUtils;

public class Checkout {
    WebDriver driver;
    WebDriverWait wait;

    public Checkout(WebDriver driver) {
        this.driver = driver;
    }

    private By checkoutHeader = By.xpath("//h1[text()='Checkout']");
    private By firstName = By.xpath("//input[@name='BillingNewAddress.FirstName']");
    private By lastName = By.xpath("//input[@name='BillingNewAddress.lastName']");
    private By emailField = By.xpath("//input[@name='BillingNewAddress.Email']");
    private By countryField = By.xpath("//select[@name='BillingNewAddress.CountryId']");
    private By stateField = By.xpath("//select[@name='BillingNewAddress.StateProvinceId']");
    private By cityField = By.xpath("//input[@name='BillingNewAddress.City']");
    private By address1Field = By.xpath("//input[@name='BillingNewAddress.Address1']");
    private By address2Field = By.xpath("//input[@name='BillingNewAddress.Address2']");
    private By postalCodeField = By.xpath("//input[@name='BillingNewAddress.ZipPostalCode']");
    private By phoneNumberField = By.xpath("//input[@name='BillingNewAddress.PhoneNumber']");
    private By billAddr_ContinueField = By.xpath("//div[@id='billing-buttons-container']/input");
    private By shipAddr_ContinueField = By.xpath("//div[@id='shipping-buttons-container']/input");
    private By shipMtd_GroundField = By.xpath("(//input[@name='shippingoption'])[1]");
    private By shipMtd_ContinueField = By.xpath("(//input[@name='shippingoption'])[1]");
    private By paymentMtd_CODField = By.xpath("(//input[@name='paymentmethod'])[1]");
    private By paymentMtd_ContinueField = By.xpath("//div[@id='payment-method-buttons-container']/input");
    private By paymentInfo_ContinueField = By.xpath("//div[@id='payment-info-buttons-container']/input");
    private By confirmOrder_TotalPriceField = By
            .xpath("//*[text()='Total:']//following::span[@class='product-price order-total']/strong");
    private By confirmOrder_Confirm = By.xpath("//div[@id='confirm-order-buttons-container']/input");

    public WebElement waitTillCheckoutHeaderVisible() {
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(checkoutHeader));
    }

    public void enterFirstName(String name) {
        driver.findElement(firstName).clear();
        driver.findElement(firstName).sendKeys(name);
    }

    public void enterLastName(String name) {
        driver.findElement(lastName).clear();
        driver.findElement(lastName).sendKeys(name);
    }

    public void enterEmail(String email) {
        driver.findElement(emailField).clear();
        driver.findElement(emailField).sendKeys(email);
    }

    public void selectCountry(String country) {
        CommonUtils.dropDownSelect(driver, country, countryField);
    }

    public void enterState(String state) {
        CommonUtils.dropDownSelect(driver, state, stateField);
    }

    public void enterCity(String city) {
        driver.findElement(cityField).clear();
        driver.findElement(cityField).sendKeys(city);
    }

    public void enterAddress1(String address1) {
        driver.findElement(address1Field).clear();
        driver.findElement(address1Field).sendKeys(address1);
    }

    public void enterPostalCode(String postalCode) {
        driver.findElement(postalCodeField).clear();
        driver.findElement(postalCodeField).sendKeys(postalCode);
    }

    public void enterPhoneNumber(String phoneNumber) {
        driver.findElement(phoneNumberField).clear();
        driver.findElement(phoneNumberField).sendKeys(phoneNumber);
    }

    public void clickBillAddr_ContinueField() {
        driver.findElement(billAddr_ContinueField).click();
    }

    public void clickShipAddr_ContinueField() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(shipAddr_ContinueField));
        driver.findElement(shipAddr_ContinueField).click();
    }

    public void clickShipMtd_ContinueField() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(shipMtd_ContinueField));
        driver.findElement(shipMtd_ContinueField).click();
    }

    public void clickPaymentMtd_ContinueField() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(paymentMtd_ContinueField));
        driver.findElement(paymentMtd_ContinueField).click();
    }

    public void clickPaymentInfo_ContinueField() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(paymentInfo_ContinueField));
        driver.findElement(paymentInfo_ContinueField).click();
    }

    public void storeTotalPrice(String totalPrice) {
        totalPrice = driver.findElement(confirmOrder_TotalPriceField).getText().trim();
    }

    public void clickConfirmOrder_Confirm() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(confirmOrder_Confirm));
        driver.findElement(confirmOrder_Confirm).click();
    }
}
