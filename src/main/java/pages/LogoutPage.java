package pages;

import base.BaseClass;
import org.openqa.selenium.By;
import utils.WaitUtils;

public class LogoutPage {

    // Stable locators
    private final By logoutLink = By.linkText("Log Out");
    private final By loginHeader = By.xpath("//div[@id='leftPanel']//h2[contains(normalize-space(),'Customer Login')]");
    private final By usernameField = By.name("username");
    private final By passwordField = By.name("password");

    public void clickLogout() {
        WaitUtils.click(logoutLink);
    }

    public boolean isLoginPageVisible() {
        // Any one of these is enough to confirm we are back on login page
        return WaitUtils.isVisible(loginHeader) || WaitUtils.isVisible(usernameField) || WaitUtils.isVisible(passwordField);
    }

    public void openAccountsOverviewDirect() {
        // This URL is stable in Parabank after login
        BaseClass.getDriver().get("https://parabank.parasoft.com/parabank/overview.htm");
    }

    public boolean isLogoutLinkVisible() {
        return WaitUtils.isVisible(logoutLink);
    }
}