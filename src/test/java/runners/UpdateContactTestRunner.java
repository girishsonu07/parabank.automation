package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

@CucumberOptions(
        features = "src/test/resources/features/updatecontact.feature",
        glue = "stepdefinitions",
        plugin = {
                "pretty",
                "html:target/updatecontact-report.html",
                "json:target/updatecontact-report.json"
        },
        monochrome = true
)
public class UpdateContactTestRunner extends AbstractTestNGCucumberTests {

    @Override
    @DataProvider(parallel = false)
    public Object[][] scenarios() {
        return super.scenarios();
    }
}