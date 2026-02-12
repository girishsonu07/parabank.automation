package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pages.LoginPage;
import pages.TransferFundsPage;
import utils.ConfigReader;

public class TransferFundsSteps {

    private final LoginPage loginPage = new LoginPage();
    private final TransferFundsPage transferPage = new TransferFundsPage();

    @Given("user is logged in for transfer module")
    public void user_is_logged_in_for_transfer_module() {
        String url = ConfigReader.get("baseUrl");
        String user = ConfigReader.get("username");
        String pass = ConfigReader.get("password");

        loginPage.open(url);
        loginPage.login(user, pass);

        Assert.assertTrue(loginPage.isAccountsOverviewVisible(),
                "Login failed. Error: " + loginPage.getErrorText());
    }

    @When("user navigates to transfer funds page")
    public void user_navigates_to_transfer_funds_page() {
        transferPage.openTransferFunds();
    }

    @Then("transfer funds page should be displayed")
    public void transfer_funds_page_should_be_displayed() {
        Assert.assertTrue(transferPage.isTransferFundsPageOpen(), "Transfer Funds page not opened");
    }

    @When("user transfers valid amount")
    public void user_transfers_valid_amount() {
        transferPage.transfer("10", 0, 1);
    }

    @When("user transfers invalid amount")
    public void user_transfers_invalid_amount() {
        // pick ONE invalid value (blank causes app to behave inconsistently)
        transferPage.transfer("abc", 0, 1);
    }

    @Then("transfer should be successful")
    public void transfer_should_be_successful() {
        Assert.assertTrue(
                transferPage.isSuccessVisible(),
                "Transfer not successful.\nError: " + transferPage.getResultText()
        );
    }

    @Then("transfer error message should be shown")
    public void transfer_error_message_should_be_shown() {
        Assert.assertTrue(
                transferPage.isErrorVisible(),
                "Expected error, but none displayed.\nPanel: " + transferPage.getResultText()
        );
    }
}