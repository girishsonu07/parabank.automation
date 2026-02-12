package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import base.BaseClass;
import pages.LoginPage;
import utils.ConfigReader;

public class LoginSteps {

    private final LoginPage loginPage = new LoginPage();

    private final By rightPanel = By.id("rightPanel");

    @Given("user is on login page")
    public void user_is_on_login_page() {
        WebDriver driver = BaseClass.getDriver();

        loginPage.open(getAny("baseUrl", "url", "appUrl"));

        Assert.assertTrue(loginPage.isUsernameVisible(), "Username field not visible on login page");
        Assert.assertTrue(loginPage.isPasswordVisible(), "Password field not visible on login page");
        Assert.assertTrue(loginPage.isLoginButtonVisible(), "Login button not visible on login page");
    }

    @When("user enters valid username and password")
    public void user_enters_valid_username_and_password() {
        String user = getAny("validUsername", "ValidUsername", "username");
        String pass = getAny("validPassword", "ValidPassword", "password");

        loginPage.login(user, pass);
        waitForLoginResult();
    }

    @When("user enters invalid username and valid password")
    public void user_enters_invalid_username_and_valid_password() {
        String pass = getAny("validPassword", "ValidPassword", "password");

        loginPage.enterUsername("wrong_user_12345");
        loginPage.enterPassword(pass);
        loginPage.clickLogin();

        waitForLoginResult();
    }

    @When("user enters valid username and invalid password")
    public void user_enters_valid_username_and_invalid_password() {
        String user = getAny("validUsername", "ValidUsername", "username");

        loginPage.enterUsername(user);
        loginPage.enterPassword("wrong_pass_12345");
        loginPage.clickLogin();

        waitForLoginResult();
    }

    @When("user enters invalid username and invalid password")
    public void user_enters_invalid_username_and_invalid_password() {
        loginPage.enterUsername("wrong_user_12345");
        loginPage.enterPassword("wrong_pass_12345");
        loginPage.clickLogin();

        waitForLoginResult();
    }

    @When("user clicks login without entering credentials")
    public void user_clicks_login_without_entering_credentials() {
        loginPage.enterUsername("");
        loginPage.enterPassword("");
        loginPage.clickLogin();

        waitForLoginResult();
    }

    @Then("user should be navigated to accounts overview page")
    public void user_should_be_navigated_to_accounts_overview_page() {
        Assert.assertTrue(
                loginPage.isAccountsOverviewVisible(),
                "Accounts Overview not visible after valid login."
        );
    }

    @Then("error message should be displayed for invalid login")
    public void error_message_should_be_displayed_for_invalid_login() {

        // If this is true, it means session leakage happened
        if (loginPage.isAccountsOverviewVisible()) {
            Assert.fail("Login unexpectedly succeeded / session was active. (Accounts Overview is visible)");
        }

        boolean errorVisible = loginPage.isErrorVisible();

        String text = "";
        try {
            text = BaseClass.getDriver().findElement(rightPanel).getText();
        } catch (Exception ignored) {}

        Assert.assertTrue(
                errorVisible || text.toLowerCase().contains("error") || text.toLowerCase().contains("invalid"),
                "Error message not displayed.\nRightPanel:\n" + text
        );
    }

    @Then("all login page UI elements should be visible")
    public void all_login_page_ui_elements_should_be_visible() {
        Assert.assertTrue(loginPage.isUsernameVisible(), "Username field not visible");
        Assert.assertTrue(loginPage.isPasswordVisible(), "Password field not visible");
        Assert.assertTrue(loginPage.isLoginButtonVisible(), "Login button not visible");
        Assert.assertTrue(loginPage.isRegisterLinkVisible(), "Register link not visible");
        Assert.assertTrue(loginPage.isForgotLoginVisible(), "Forgot login link not visible");
    }

    // ---------------- helpers ----------------

    private void waitForLoginResult() {
        long end = System.currentTimeMillis() + 15000;
        while (System.currentTimeMillis() < end) {
            if (loginPage.isAccountsOverviewVisible() || loginPage.isErrorVisible()) return;
            try { Thread.sleep(200); } catch (InterruptedException ignored) {}
        }
    }

    private String getAny(String... keys) {
        for (String k : keys) {
            try {
                String v = ConfigReader.get(k);
                if (v != null && !v.trim().isEmpty()) return v.trim();
            } catch (Exception ignored) {}
        }
        throw new RuntimeException("Missing required key in config.properties. Tried: " + String.join(", ", keys));
    }
}