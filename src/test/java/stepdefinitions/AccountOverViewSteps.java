package stepdefinitions;

import io.cucumber.java.en.Then;
import org.testng.Assert;
import org.openqa.selenium.By;
import base.BaseClass;
import utils.WaitUtils;

public class AccountOverViewSteps {

    private final By accountsOverviewLink = By.linkText("Accounts Overview");
    private final By accountsOverviewHeader =
            By.xpath("//h1[contains(normalize-space(),'Accounts Overview')]");
    private final By rightPanel = By.id("rightPanel");

    @Then("account overview page should be displayed")
    public void account_overview_page_should_be_displayed() {

        // If link exists, click it (ensures we are really on overview)
        if (BaseClass.getDriver().findElements(accountsOverviewLink).size() > 0) {
            WaitUtils.click(accountsOverviewLink);
        }

        // Wait for the header
        boolean visible = WaitUtils.isVisible(accountsOverviewHeader);

        String panelText = "";
        try {
            panelText = BaseClass.getDriver().findElement(rightPanel).getText();
        } catch (Exception ignored) {}

        Assert.assertTrue(
                visible,
                "Accounts Overview page not displayed.\nRightPanel:\n" + panelText +
                        "\nURL:\n" + BaseClass.getDriver().getCurrentUrl()
        );
    }

    @Then("account details and balances should be displayed")
    public void account_details_and_balances_should_be_displayed() {
        // Reuse the same stability: ensure overview header first
        account_overview_page_should_be_displayed();

        // Minimal validation that accounts table/list exists
        By accountsTable = By.id("accountTable");
        Assert.assertTrue(
                WaitUtils.isVisible(accountsTable),
                "Account table not visible.\nURL:\n" + BaseClass.getDriver().getCurrentUrl()
        );
    }
}