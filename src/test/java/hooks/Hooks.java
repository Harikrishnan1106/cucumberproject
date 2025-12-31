package hooks;

import java.io.ByteArrayInputStream;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.qameta.allure.Allure;
import utils.AllureUtils;
import utils.ConfigReader;
import utils.DriverFactory;

public class Hooks {

    @Before
    public void beforeScenario(Scenario scenario) {
        System.out.println("Starting Scenario: " + scenario.getName());
        String browser = ConfigReader.get("browser");
        DriverFactory.initDriver(browser);
    }

    @AfterStep
    public void addScreenshotAfterEachStep(Scenario scenario) {
        if (!ConfigReader.getBoolean("screenshot.each.step")) {
            return;
        }
        WebDriver driver = DriverFactory.getDriver();
        if (driver == null) {
            return;
        }
        try {
            AllureUtils.attachScreenshot(driver, "Step Screenshot - " + scenario.getName());
        } catch (Exception e) {
            System.out.println("Unable to capture screenshot" + e.getMessage());
        }
    }

    @After
    public void afterScenario(Scenario scenario) {
        // WebDriver driver = DriverFactory.getDriver();
        // if (scenario.isFailed() && driver != null) {
        // AllureUtils.attachScreenshot(driver, "FAILED - " + scenario.getName());
        // }
        if (scenario.isFailed()) {

            WebDriver driver = DriverFactory.getDriver();

            byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);

            // ALLURE attachment
            Allure.addAttachment(
                    "Failure Screenshot - " + scenario.getName(),
                    new ByteArrayInputStream(screenshot));
        }

        DriverFactory.quitDriver();
        System.out.println("Finished Scenario: " + scenario.getName());
    }
}
