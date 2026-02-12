package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

@CucumberOptions(
        features = "src/test/resources/features/login.feature",
        glue = {
                "stepdefinitions",
                "hooks"   // remove this line if Hooks is inside stepdefinitions package
        },
        plugin = {
                "pretty",
                "html:target/cucumber-reports/login-report.html"
        },
        monochrome = true,
        publish = false
)
public class LoginTestRunner extends AbstractTestNGCucumberTests {

    @Override
    @DataProvider(parallel = false)
    public Object[][] scenarios() {
        return super.scenarios();
    }
}