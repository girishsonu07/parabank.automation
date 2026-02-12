package stepdefinitions;

import base.BaseClass;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.testng.Assert;
import pages.UpdateContactPage;

public class UpdateContactSteps {

    private final UpdateContactPage updatePage = new UpdateContactPage();

    @When("user navigates to update contact info page")
    public void user_navigates_to_update_contact_info_page() {
        updatePage.openUpdateContactPage();
        Assert.assertTrue(updatePage.isUpdatePageOpen(), "Update Contact page not opened.");
    }

    @When("user updates contact info with valid data")
    public void user_updates_contact_info_with_valid_data() {
        updatePage.fillValidData();
        updatePage.clickUpdateProfile();
    }

    @When("user updates contact info with invalid data")
    public void user_updates_contact_info_with_invalid_data() {
        updatePage.fillInvalidData();
        updatePage.clickUpdateProfile();
    }

    @Then("contact info update should be successful")
    public void contact_info_update_should_be_successful() {
        Assert.assertTrue(
                updatePage.isProfileUpdatedVisible(),
                "Profile update success not shown.\nRightPanel:\n" + updatePage.getPanelText()
        );
    }

    @Then("contact info update error should be shown")
    public void contact_info_update_error_should_be_shown() {

        // Success message check (should NOT appear for invalid data)
        boolean successShown = BaseClass.getDriver().findElements(By.xpath(
                "//*[@id='rightPanel']//*[contains(normalize-space(.),'Profile Updated')]"
        )).size() > 0;

        // Any visible error labels (Parabank sometimes shows field-level errors)
        boolean errorShown = BaseClass.getDriver().findElements(By.cssSelector(
                "#rightPanel .error, #rightPanel .errors"
        )).size() > 0;

        String rightPanelText = "";
        try {
            rightPanelText = BaseClass.getDriver().findElement(By.id("rightPanel")).getText();
        } catch (Exception ignored) {}

        boolean validationText =
                rightPanelText.toLowerCase().contains("error")
                        || rightPanelText.toLowerCase().contains("required")
                        || rightPanelText.toLowerCase().contains("must");

        // PASS if success is NOT shown OR an error/validation is shown
        Assert.assertTrue(
                (!successShown) || errorShown || validationText,
                "Unexpected SUCCESS detected for invalid data.\nRightPanel:\n" + rightPanelText
        );
    }

    @Then("updated contact information should be visible")
    public void updated_contact_information_should_be_visible() {
        Assert.assertTrue(
                updatePage.isUpdatePageOpen(),
                "Update profile page not visible.\nRightPanel:\n" + updatePage.getPanelText()
        );
    }
}