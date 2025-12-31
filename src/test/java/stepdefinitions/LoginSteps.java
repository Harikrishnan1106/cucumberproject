package stepdefinitions;

import org.openqa.selenium.WebDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.LoginPage;
import utils.ConfigReader;
import utils.DriverFactory;

public class LoginSteps {
    private WebDriver driver;
    private LoginPage loginPage;

    public LoginSteps() {
        this.driver = DriverFactory.getDriver();
        this.loginPage = new LoginPage(driver);
    }

    @Given("user launches the application")
    public void user_launches_the_application() {
        driver.get(ConfigReader.get("base.url"));
    }

    @Given("user is on login page")
    public void user_is_on_login_page() {
        loginPage.waitTillLogoVisible();
        loginPage.clickLoginHomeScreen();
    }

    @When("user logs in with username {string} and password {string}")
    public void user_logs_in_with_username_and_password(String email, String password) {
        loginPage.enterEmail(email);
        loginPage.enterPassword(password);
        loginPage.clickLogin();
    }

    @When("user logs in with invalid username {string} and invalid password {string}")
    public void user_logs_in_with_invalid_username_and_invalid_password(String email, String password) {
        loginPage.enterEmail(email);
        loginPage.enterPassword(password);
        loginPage.clickLogin();
    }

    @Then("user should see the dashboard {string}")
    public void user_should_see_the_dashboard(String email) {
        loginPage.isEmailDisplayed(email);
    }

    @Then("user should not see the dashboard")
    public void user_should_not_see_the_dashboard() {
        loginPage.verifyLoginErrorMsg();
    }
}
