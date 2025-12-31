package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ShoppingCart {
    WebDriver driver;

    public ShoppingCart(WebDriver driver) {
        this.driver = driver;
    }

    private By shoppingCartHeader = By.xpath("//h1[text()='Shopping cart']");
    private By Country = By.xpath("//select[@name='CountryId']");
    private By State = By.xpath("//select[@name='StateProvinceId']");
    private By postalCode = By.xpath("//input[@name='ZipPostalCode']");
    private By estimateShipping = By.xpath("//input[@name='estimateshipping']");
    private By shippingResults = By.xpath("//ul[@class='shipping-results']");
    private By terms = By.xpath("//input[@id='termsofservice']");
    private By checkOut=By.xpath("//button[@id='checkout']");
    

}
