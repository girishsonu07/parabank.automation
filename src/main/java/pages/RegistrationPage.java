package pages;

import base.BaseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;

public class RegistrationPage {

    private final WebDriver driver() { return BaseClass.getDriver(); }

    // Navigation
    private final By registerLink = By.linkText("Register");
    private final By registerHeader = By.xpath("//h1[contains(normalize-space(),'Signing up is easy')]");

    // Form fields
    private final By firstName = By.id("customer.firstName");
    private final By lastName = By.id("customer.lastName");
    private final By address = By.id("customer.address.street");
    private final By city = By.id("customer.address.city");
    private final By state = By.id("customer.address.state");
    private final By zipCode = By.id("customer.address.zipCode");
    private final By phone = By.id("customer.phoneNumber");
    private final By ssn = By.id("customer.ssn");

    private final By username = By.id("customer.username");
    private final By password = By.id("customer.password");
    private final By confirm = By.id("repeatedPassword");

    private final By registerBtn = By.xpath("//input[@value='Register']");

    // Result panel
    private final By rightPanel = By.id("rightPanel");
    private final By errorMsg = By.cssSelector("#rightPanel .error, #rightPanel span.error");
    private final By successMsg = By.xpath(
            "//*[@id='rightPanel']//*[contains(translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'your account was created')]"
    );
    private final By logoutLink = By.linkText("Log Out");

    public void openRegistrationPage() {
        WaitUtils.click(registerLink);
        WaitUtils.visible(registerHeader);
    }

    public boolean isRegistrationPageOpen() {
        return WaitUtils.isVisible(registerHeader);
    }

    public void registerValid(String u, String p) {
        fillAllMandatory(u, p);
        WaitUtils.click(registerBtn);
        waitForRegisterResult();
    }

    public void registerMissingMandatory(String u, String p) {
        // intentionally skip some required fields to trigger validation error
        WaitUtils.type(firstName, "Test");
        WaitUtils.type(lastName, "User");
        WaitUtils.type(username, u);
        WaitUtils.type(password, p);
        WaitUtils.type(confirm, p);

        WaitUtils.click(registerBtn);
        waitForRegisterResult();
    }

    private void fillAllMandatory(String u, String p) {
        WaitUtils.type(firstName, "Test");
        WaitUtils.type(lastName, "User");
        WaitUtils.type(address, "Street 1");
        WaitUtils.type(city, "Bangalore");
        WaitUtils.type(state, "KA");
        WaitUtils.type(zipCode, "560001");
        WaitUtils.type(phone, "9999999999");
        WaitUtils.type(ssn, "1234");

        WaitUtils.type(username, u);
        WaitUtils.type(password, p);
        WaitUtils.type(confirm, p);
    }

    public void waitForRegisterResult() {
        // Wait until either success OR error OR logout appears OR rightPanel text changes
        final String before = WaitUtils.getText(rightPanel);

        utils.WaitUtils.anyVisible(successMsg, errorMsg, logoutLink);

        // Sometimes ParaBank shows success in rightPanel text but not as separate element
        // so we also accept rightPanel text change as a fallback.
        String after = WaitUtils.getText(rightPanel);
        if (after != null && !after.trim().isEmpty() && !after.equals(before)) {
            return;
        }
    }

    public boolean isRegistrationSuccess() {
        // success can be either successMsg OR logout link present
        return WaitUtils.isVisible(successMsg) || WaitUtils.isVisible(logoutLink);
    }

    public boolean isErrorVisible() {
        return WaitUtils.isVisible(errorMsg);
    }

    public String getErrorText() {
        return WaitUtils.getText(errorMsg);
    }

    public String getRightPanelText() {
        return WaitUtils.getText(rightPanel);
    }
}