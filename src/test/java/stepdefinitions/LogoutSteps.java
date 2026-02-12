package stepdefinitions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pages.LogoutPage;

public class LogoutSteps {

    private final LogoutPage logoutPage = new LogoutPage();

    @When("user logs out")
    public void user_logs_out() {
        // Safety check: if logout not visible, it means user isn't logged in
        Assert.assertTrue(logoutPage.isLogoutLinkVisible(), "Logout link not visible. User may not be logged in.");
        logoutPage.clickLogout();
    }

    @When("user tries to open accounts overview page directly")
    public void user_tries_to_open_accounts_overview_page_directly() {
        logoutPage.openAccountsOverviewDirect();
    }

    @Then("user should be redirected to login page")
    public void user_should_be_redirected_to_login_page() {
        Assert.assertTrue(
                logoutPage.isLoginPageVisible(),
                "User is NOT on login page after logout / direct access. Session might still be active."
        );
    }
}