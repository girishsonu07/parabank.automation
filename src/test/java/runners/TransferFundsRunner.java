package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources/features/transferfunds.feature",
        glue = {"stepdefinitions"},
        plugin = {
                "pretty",
                "html:test-output/transferfunds-report.html",
                "json:test-output/transferfunds-report.json"
        },
        monochrome = true
)
public class TransferFundsRunner extends AbstractTestNGCucumberTests {
}