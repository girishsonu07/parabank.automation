 package pages;

import base.BaseClass;
import org.openqa.selenium.By;
import utils.WaitUtils;

public class LoginPage {

    // ===== Locators =====
    private final By username = By.name("username");
    private final By password = By.name("password");
    private final By loginBtn  = By.xpath("//input[@value='Log In' or @value='Log In ']");

    // ParaBank error message can appear in different places depending on build/theme.
    // We'll use a stable "any of these" strategy inside methods.
    private final By errorMsgPrimary = By.cssSelector("#rightPanel p.error, #rightPanel .error");
    private final By errorMsgFallback = By.cssSelector("p.error, .error");

    private final By accountsOverviewHeader =
            By.xpath("//h1[contains(normalize-space(),'Accounts Overview')]");

    private final By registerLink = By.linkText("Register");
    private final By forgotLoginLink = By.linkText("Forgot login info?");

    // ===== Actions =====
    public void open(String url) {
        BaseClass.getDriver().get(url);
        // Ensure page loaded enough to interact
        WaitUtils.isVisible(username);
    }

    public void enterUsername(String user) {
        WaitUtils.type(username, user);
    }

    public void enterPassword(String pass) {
        WaitUtils.type(password, pass);
    }

    public void clickLogin() {
        WaitUtils.click(loginBtn);
    }

    public void login(String user, String pass) {
        enterUsername(user);
        enterPassword(pass);
        clickLogin();
    }

    // ===== Verifications =====
    public boolean isAccountsOverviewVisible() {
        return WaitUtils.isVisible(accountsOverviewHeader);
    }

    public boolean isErrorVisible() {
        // try primary location first, then fallback
        if (WaitUtils.isVisible(errorMsgPrimary)) return true;
        return WaitUtils.isVisible(errorMsgFallback);
    }

    public String getErrorText() {
        // return text from whichever error is visible
        if (WaitUtils.isVisible(errorMsgPrimary)) return WaitUtils.getText(errorMsgPrimary);
        if (WaitUtils.isVisible(errorMsgFallback)) return WaitUtils.getText(errorMsgFallback);
        return "";
    }

    // Optional: stable validation for invalid login
    public boolean isInvalidLoginMessageShown() {
        String txt = getErrorText().toLowerCase();
        return !txt.isBlank() && (txt.contains("could not be verified") || txt.contains("error"));
    }

    public boolean isUsernameVisible() {
        return WaitUtils.isVisible(username);
    }

    public boolean isPasswordVisible() {
        return WaitUtils.isVisible(password);
    }
    
    public boolean isActive() {
    	return false;
    }

    public boolean isLoginButtonVisible() {
        return WaitUtils.isVisible(loginBtn);
    }

    public boolean isRegisterLinkVisible() {
        return WaitUtils.isVisible(registerLink);
    }

    public boolean isForgotLoginVisible() {
        return WaitUtils.isVisible(forgotLoginLink);
    }
}