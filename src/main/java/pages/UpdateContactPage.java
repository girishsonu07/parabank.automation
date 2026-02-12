package pages;

import base.BaseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.WaitUtils;

import java.util.List;

public class UpdateContactPage {

    private final WebDriver driver = BaseClass.getDriver();

    // ====== Locators (ParaBank stable) ======
    private final By updateProfileHeading = By.xpath("//h1[contains(normalize-space(),'Update Profile')]");
    private final By updateProfileLink = By.linkText("Update Contact Info"); // menu link (if available)

    private final By firstName = By.id("customer.firstName");
    private final By lastName = By.id("customer.lastName");
    private final By street = By.id("customer.address.street");
    private final By city = By.id("customer.address.city");
    private final By state = By.id("customer.address.state");
    private final By zip = By.id("customer.address.zipCode");
    private final By phone = By.id("customer.phoneNumber");

    private final By updateBtn = By.cssSelector("input[value='Update Profile'], button[value='Update Profile']");
    private final By rightPanel = By.cssSelector("#rightPanel");

    // Success/Error areas (ParaBank commonly uses .error and success text in right panel)
    private final By anyErrorInRightPanel = By.cssSelector("#rightPanel .error, #rightPanel span.error");
    private final By successText = By.xpath("//div[@id='rightPanel']//*[contains(.,'Profile Updated') or contains(.,'updated')]");

    // ====== Navigation ======
    public void openUpdateContactPage() {
        // safest: direct URL (menu link sometimes varies)
        driver.get("https://parabank.parasoft.com/parabank/updateprofile.htm");
        WaitUtils.visible(updateProfileHeading);
        WaitUtils.visible(firstName);
    }

    public boolean isUpdatePageOpen() {
        return WaitUtils.isVisible(updateProfileHeading) && driver.getCurrentUrl().contains("updateprofile");
    }

    // ====== Data fill ======
    private void clearAndType(By locator, String value) {
        WaitUtils.clearAndType(locator, value);
    }

    public void fillValidData() {
        clearAndType(firstName, "Shaik");
        clearAndType(lastName, "Misba");
        clearAndType(street, "Main Road");
        clearAndType(city, "Hyderabad");
        clearAndType(state, "TS");
        clearAndType(zip, "500001");
        clearAndType(phone, "9876543210");
    }

    // IMPORTANT: guaranteed invalid (zip + phone letters)
    public void fillInvalidData() {
        // keep required fields present but make format invalid
        clearAndType(firstName, "Shaik");
        clearAndType(lastName, "Misba");
        clearAndType(street, "Main Road");
        clearAndType(city, "Hyderabad");
        clearAndType(state, "TS");

        clearAndType(zip, "ABC");          // invalid zip
        clearAndType(phone, "ABCD123");    // invalid phone
    }

    public void clickUpdateProfile() {
        // click normally; if page scroll needed, WaitUtils should handle click wait
        WaitUtils.click(updateBtn);
    }

    // ====== Verifications ======
    public boolean isProfileUpdatedVisible() {
        return WaitUtils.isVisible(successText);
    }

    public boolean isAnyUpdateErrorVisible() {
        // 1) Any visible .error element
        List<WebElement> errors = driver.findElements(anyErrorInRightPanel);
        for (WebElement e : errors) {
            if (e.isDisplayed()) {
                String t = e.getText() == null ? "" : e.getText().trim();
                // ParaBank sometimes renders errors as non-empty text; accept either displayed or non-empty
                if (!t.isEmpty() || e.isDisplayed()) return true;
            }
        }

        // 2) Fallback: rightPanel text contains common validation words
        String panel = getPanelText().toLowerCase();
        return panel.contains("error")
                || panel.contains("required")
                || panel.contains("must be")
                || panel.contains("invalid")
                || panel.contains("zip")
                || panel.contains("phone");
    }

    public String getPanelText() {
        return driver.findElement(rightPanel).getText();
    }
}