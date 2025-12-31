package stepdefinitions;

import org.openqa.selenium.WebDriver;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.BookCatScreen;
import pages.Categories;
import pages.Checkout;
import pages.ShoppingCart;
import pages.SingleProductInfo;

public class BuyBooks {
    private WebDriver driver;
    private Categories categories = new Categories(driver);
    private BookCatScreen bookCatScreen = new BookCatScreen(driver);
    private SingleProductInfo singleProductInfo = new SingleProductInfo(driver);
    private Checkout checkout = new Checkout(driver);
    private ShoppingCart shoppingCart = new ShoppingCart(driver);

    @When("user navigates to Books Category")
    public void user_navigates_to_books_category() {
        categories.clickBookCategory();
    }

    @When("user selects the book")
    public void user_selects_the_book() {
        bookCatScreen.selectSortBy("Name: Z to A");
        bookCatScreen.clickFirstItem();
    }

    @When("user adds the books to cart")
    public void user_adds_the_books_to_cart() {
        singleProductInfo.clickOnAddToCart();
        singleProductInfo.verifySuccessMsg();
    }

    @When("user proceeds to checkout")
    public void user_proceeds_to_checkout() {
        // Write code here that turns the phrase above into concrete actions
        throw new io.cucumber.java.PendingException();
    }

    @Then("user should be place the order Successfully")
    public void user_should_be_place_the_order_successfully() {
        // Write code here that turns the phrase above into concrete actions
        throw new io.cucumber.java.PendingException();
    }
}
