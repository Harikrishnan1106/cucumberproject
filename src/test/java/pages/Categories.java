package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Categories {
    private WebDriver driver;
    private WebDriverWait wait;

    public Categories(WebDriver driver) {
        this.driver = driver;
    }

    private By books = By.xpath("//div[@class='header-menu']/ul[1]/li[1]/a");
    private By computers = By.xpath("//div[@class='header-menu']/ul[1]/li[2]/a");
    private By electronics = By.xpath("//div[@class='header-menu']/ul[1]/li[3]/a");
    private By apparel_shoes = By.xpath("//div[@class='header-menu']/ul[1]/li[4]/a");
    private By digitalDownloads = By.xpath("//div[@class='header-menu']/ul[1]/li[5]/a");
    private By jewelley = By.xpath("//div[@class='header-menu']/ul[1]/li[6]/a");
    private By giftCards = By.xpath("//div[@class='header-menu']/ul[1]/li[7]/a");

    private By shoppingCart = By.xpath("//li[@id='topcartlink']/a/span[1]");

    public void clickBookCategory() {
        driver.findElement(books).click();
    }

    public void clickShoppingCart() {
        driver.findElement(shoppingCart).click();
    }
}
