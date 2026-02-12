package stepdefinitions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pages.RegistrationPage;

public class RegistrationSteps {

    private final RegistrationPage regPage = new RegistrationPage();
    private final String password = "Pass@12345";
    private String username;

    @When("user navigates to registration page")
    public void user_navigates_to_registration_page() {
        regPage.openRegistrationPage();
    }

    @Then("registration page should be opened")
    public void registration_page_should_be_opened() {
        Assert.assertTrue(regPage.isRegistrationPageOpen(), "Registration page not opened");
    }

    @When("user registers new account with valid details")
    public void user_registers_new_account_with_valid_details() {
        username = "user" + System.currentTimeMillis();
        regPage.registerValid(username, password);
    }

    @When("user registers new account with missing mandatory fields")
    public void user_registers_new_account_with_missing_mandatory_fields() {
        username = "user" + System.currentTimeMillis();
        regPage.registerMissingMandatory(username, password);
    }

    @Then("registration success message should be displayed")
    public void registration_success_message_should_be_displayed() {
        Assert.assertTrue(
                regPage.isRegistrationSuccess(),
                "Registration not successful.\nError: " + regPage.getErrorText()
                        + "\nRightPanel: " + regPage.getRightPanelText()
        );
    }

    @Then("user registration should be successful")
    public void user_registration_should_be_successful() {
        // same validation as above, but for your other feature line
        registration_success_message_should_be_displayed();
    }

    @Then("user registration should show error")
    public void user_registration_should_show_error() {
        Assert.assertTrue(
                regPage.isErrorVisible(),
                "Expected error not displayed.\nRightPanel: " + regPage.getRightPanelText()
        );
    }
}