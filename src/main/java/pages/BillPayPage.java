package pages;

import base.BaseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;
import utils.WaitUtils;

public class BillPayPage {

    private WebDriver d() { return BaseClass.getDriver(); }

    // Navigation + Page check
    private final By billPayLink = By.linkText("Bill Pay");
    private final By header = By.xpath("//h1[contains(normalize-space(),'Bill Pay')]");

    // ✅ Correct locators (ParaBank uses NAME, not ID)
    private final By payeeName   = By.name("payee.name");
    private final By payeeAddr   = By.name("payee.address.street");
    private final By payeeCity   = By.name("payee.address.city");
    private final By payeeState  = By.name("payee.address.state");
    private final By payeeZip    = By.name("payee.address.zipCode");
    private final By payeePhone  = By.name("payee.phoneNumber");

    private final By accountNo   = By.name("payee.accountNumber");
    private final By verifyAccNo = By.name("verifyAccount");
    private final By amount      = By.name("amount");

    private final By fromAcc     = By.name("fromAccountId");

    private final By sendPaymentBtn = By.xpath("//input[@value='Send Payment']");

    // Result
    private final By rightPanel = By.id("rightPanel");
    private final By successText = By.xpath("//*[contains(normalize-space(),'Bill Payment Complete')]");
    private final By errorText = By.cssSelector("#rightPanel span.error, #rightPanel .error");

    // ---------- Actions ----------

    public void openBillPay() {
        WaitUtils.click(billPayLink);
        WaitUtils.visible(header);
    }

    public boolean isBillPayPageOpen() {
        return WaitUtils.isVisible(header);
    }

    public void fillPayeeDetails(String name, String addr, String city,
                                 String state, String zip, String phone) {
        // ✅ this was failing because locator was wrong
        WaitUtils.type(payeeName, name);
        WaitUtils.type(payeeAddr, addr);
        WaitUtils.type(payeeCity, city);
        WaitUtils.type(payeeState, state);
        WaitUtils.type(payeeZip, zip);
        WaitUtils.type(payeePhone, phone);
    }

    public void fillPaymentDetails(String payeeAcc, String verifyAcc,
                                   String amt, int fromIndex) {
        WaitUtils.type(accountNo, payeeAcc);
        WaitUtils.type(verifyAccNo, verifyAcc);
        WaitUtils.type(amount, amt);

        // dropdown safe
        Select s = new Select(WaitUtils.visible(fromAcc));
        if (!s.getOptions().isEmpty()) {
            int safe = Math.max(0, Math.min(fromIndex, s.getOptions().size() - 1));
            s.selectByIndex(safe);
        }
    }

    public void submit() {
        WaitUtils.click(sendPaymentBtn);

        // wait for either success OR error
        WaitUtils.anyVisible(successText, errorText, rightPanel);
    }

    // ---------- Verifications ----------

    public boolean isSuccessVisible() {
        return WaitUtils.isVisible(successText)
                || (WaitUtils.isVisible(rightPanel)
                && WaitUtils.getText(rightPanel).toLowerCase().contains("bill payment complete"));
    }

    public boolean isErrorVisible() {
        return WaitUtils.isVisible(errorText);
    }

    public String getMessageText() {
        if (isErrorVisible()) return WaitUtils.getText(errorText);
        if (WaitUtils.isVisible(rightPanel)) return WaitUtils.getText(rightPanel);
        return "";
    }
}