package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources/features/logout.feature",
        glue = {"stepdefinitions"},
        plugin = {"pretty"}
)
public class LogoutRunner extends AbstractTestNGCucumberTests {
}
