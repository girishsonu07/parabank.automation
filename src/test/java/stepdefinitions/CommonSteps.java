package stepdefinitions;

import io.cucumber.java.en.Given;
import org.testng.Assert;
import pages.LoginPage;
import utils.ConfigReader;
import utils.WaitUtils;

import org.openqa.selenium.By;

public class CommonSteps {

    private final LoginPage loginPage = new LoginPage();

    // Stable post-login signals (ParaBank)
    private final By logoutLink = By.linkText("Log Out");
    private final By accountsOverviewHeader =
            By.xpath("//h1[contains(normalize-space(),'Accounts Overview')]");

    @Given("user is logged in")
    public void user_is_logged_in() {

        // Your config has: validUsername, validPassword, baseUrl
        String u = ConfigReader.getOptional("username", null);
        String p = ConfigReader.getOptional("password", null);
        String baseUrl = ConfigReader.getOptional(
                "baseUrl",
                "https://parabank.parasoft.com/parabank/index.htm"
        );

        if (u == null || u.isBlank() || p == null || p.isBlank()) {
            throw new RuntimeException(
                    "Missing login credentials in config.properties. " +
                    "Add validUsername and validPassword."
            );
        }

        loginPage.open(baseUrl);
        loginPage.login(u, p);

        // Wait for successful login (either is fine)
        boolean loggedIn = WaitUtils.isVisible(logoutLink) || WaitUtils.isVisible(accountsOverviewHeader);
        Assert.assertTrue(loggedIn, "Login not successful: Log Out / Accounts Overview not visible");
    }
}