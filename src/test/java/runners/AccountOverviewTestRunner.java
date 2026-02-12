package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources/features/AccountOver.feature",
        glue = "stepdefinitions",
        plugin = {
                "pretty",
                "html:target/account-overview-report.html",
                "json:target/account-overview.json"
        },
        monochrome = true
)

public class AccountOverviewTestRunner extends AbstractTestNGCucumberTests {
}