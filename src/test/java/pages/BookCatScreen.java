package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import utils.CommonUtils;

public class BookCatScreen {
    WebDriver driver;

    public BookCatScreen(WebDriver driver) {
        this.driver = driver;
    }

    private By sortBy = By.xpath("//select[@id='products-orderby']");
    private By firstItem = By.xpath("(//div[@class='product-item'][.//input[@value='Add to cart']]//img)[1]");

    public void selectSortBy(String value) {
        CommonUtils.dropDownSelect(driver, value, sortBy);
    }

    public void clickFirstItem() {
        driver.findElement(firstItem).click();
    }

}
