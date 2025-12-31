package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features = "src/test/resources/features/buyBook.feature", glue = { "stepdefinitions",
        "hooks" },
        // tags = "@smoke",
        plugin = {
                "pretty",
                "html:target/cucumber-reports.html",
                "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm",
                "json:target/cucumber.json"
        }, monochrome = true)
public class TestRunner extends AbstractTestNGCucumberTests {
}
