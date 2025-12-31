package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SingleProductInfo {
    WebDriver driver;
    WebDriverWait wait;

    public SingleProductInfo(WebDriver driver) {
        this.driver = driver;
    }

    private By addToCart = By.xpath("//*[contains(@id,'add-to-cart-button')]");
    private By successMsg = By.xpath("//*[contains(text(),'The product has been added to your ')]");

    public void clickOnAddToCart() {
        driver.findElement(addToCart).click();
    }

    public WebElement verifySuccessMsg() {
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(successMsg));
    }

}
