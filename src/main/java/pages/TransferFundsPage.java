package pages;

import base.BaseClass;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.WaitUtils;

import java.time.Duration;
import java.util.List;

public class TransferFundsPage {

    private WebDriver d() { return BaseClass.getDriver(); }

    // Navigation
    private final By transferFundsLink     = By.linkText("Transfer Funds");
    private final By headerTransferFunds   = By.xpath("//h1[normalize-space()='Transfer Funds']");

    // Form
    private final By amount     = By.id("amount");
    private final By fromAcc    = By.id("fromAccountId");
    private final By toAcc      = By.id("toAccountId");
    private final By transferBtn= By.xpath("//input[@value='Transfer']");

    // Result area
    private final By rightPanel     = By.id("rightPanel");
    private final By successHeader  = By.xpath("//h1[normalize-space()='Transfer Complete']");
    private final By errorSpan      = By.cssSelector("#rightPanel span.error, #rightPanel .error");

    private WebDriverWait wait25() {
        return new WebDriverWait(d(), Duration.ofSeconds(25));
    }

    public void openTransferFunds() {
        WaitUtils.safeClick(transferFundsLink);
        WaitUtils.visible(headerTransferFunds);
        WaitUtils.visible(amount);
    }

    public boolean isTransferFundsPageOpen() {
        return WaitUtils.isVisible(headerTransferFunds) && WaitUtils.isVisible(amount);
    }

    public void transfer(String amt, int fromIndex, int toIndex) {
        WaitUtils.visible(amount);

        // capture rightPanel text BEFORE click (to detect change)
        String before = safeText(rightPanel);

        // fill
        WaitUtils.clearAndType(amount, amt);

        // dropdowns (safe)
        selectIndexSafe(fromAcc, fromIndex);
        selectIndexSafe(toAcc, toIndex);

        // click
        WaitUtils.safeClick(transferBtn);

        // wait for: success OR error OR rightPanel text changed OR browser validation message
        waitForTransferResult(before);
    }

    private void waitForTransferResult(String beforePanelText) {
        wait25().until(driver -> {
            // 1) Success visible
            if (isSuccessVisible()) return true;

            // 2) Error visible (server side)
            if (isServerErrorVisible()) return true;

            // 3) Right panel changed (means submit happened)
            String after = safeText(rightPanel);
            if (!after.isEmpty() && !after.equals(beforePanelText)) {
                // if it changed, we consider "result arrived" even if no span.error
                return true;
            }

            // 4) Browser/HTML validation blocked submit (blank/non-numeric)
            // If this returns non-empty, it means the browser is rejecting the input.
            String validation = getHtmlValidationMessage(amount);
            return validation != null && !validation.trim().isEmpty();
        });
    }

    public boolean isSuccessVisible() {
        if (WaitUtils.isVisible(successHeader)) return true;

        String panel = safeText(rightPanel).toLowerCase();
        return panel.contains("transfer complete");
    }

    // server-side error span OR rightPanel contains error-like words AFTER submit
    private boolean isServerErrorVisible() {
        if (WaitUtils.isVisible(errorSpan)) return true;

        String panel = safeText(rightPanel).toLowerCase();
        return panel.contains("error") ||
               panel.contains("invalid") ||
               (panel.contains("please") && panel.contains("enter")) ||
               panel.contains("required") ||
               panel.contains("amount");
    }

    public boolean isErrorVisible() {
        // either server-side error OR browser validation
        if (isServerErrorVisible()) return true;

        String validation = getHtmlValidationMessage(amount);
        return validation != null && !validation.trim().isEmpty();
    }

    public String getResultText() {
        // 1) browser validation (best for "" / "abc" cases)
        String validation = getHtmlValidationMessage(amount);
        if (validation != null && !validation.trim().isEmpty()) {
            return validation.trim();
        }

        // 2) page error span
        if (WaitUtils.isVisible(errorSpan)) {
            String t = WaitUtils.getText(errorSpan);
            return t == null ? "" : t.trim();
        }

        // 3) fallback rightPanel
        String panel = safeText(rightPanel);
        return panel.trim();
    }

    private String safeText(By locator) {
        try {
            if (!WaitUtils.isVisible(locator)) return "";
            String t = WaitUtils.getText(locator);
            return t == null ? "" : t.trim();
        } catch (Exception e) {
            return "";
        }
    }

    private void selectIndexSafe(By dropdown, int idx) {
        WebElement el = WaitUtils.visible(dropdown);
        Select s = new Select(el);
        List<WebElement> options = s.getOptions();
        if (options == null || options.isEmpty()) return;

        int safe = Math.max(0, Math.min(idx, options.size() - 1));
        s.selectByIndex(safe);
    }

    private String getHtmlValidationMessage(By inputLocator) {
        try {
            WebElement el = d().findElement(inputLocator);
            JavascriptExecutor js = (JavascriptExecutor) d();
            Object msg = js.executeScript("return arguments[0].validationMessage;", el);
            return msg == null ? "" : msg.toString();
        } catch (Exception e) {
            return "";
        }
    }
}