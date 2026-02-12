package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources/features/billpay.feature",
        glue = {"stepdefinitions"},
        plugin = {
                "pretty",
                "html:target/billpay-report.html"
        },
        monochrome = true
)

public class BillPayTestRunner extends AbstractTestNGCucumberTests {
}