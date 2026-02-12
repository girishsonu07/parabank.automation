package pages;

import base.BaseClass;
import org.openqa.selenium.By;
import utils.WaitUtils;

public class AccountsPage {

    // Header + table (ParaBank stable)
    private final By overviewHeader = By.xpath("//h1[contains(normalize-space(),'Accounts Overview')]");
    private final By accountTable = By.id("accountTable");

    // rows + balances
    private final By accountRows = By.cssSelector("#accountTable tbody tr");
    private final By balanceCells = By.cssSelector("#accountTable tbody tr td:nth-child(2)");

    // logout
    private final By logoutLink = By.linkText("Log Out");

    // login panel back (after logout)
    private final By loginBtn = By.xpath("//input[@value='Log In']");

    // ======= Verifications =======

    public boolean isOnAccountsOverview() {
        return WaitUtils.isVisible(overviewHeader);
    }

    public boolean isAccountTableVisible() {
        return WaitUtils.isVisible(accountTable);
    }

    public int getAccountsRowCount() {
        WaitUtils.visible(accountTable); // wait until table visible
        return BaseClass.getDriver().findElements(accountRows).size();
    }

    public int getBalanceCellCount() {
        WaitUtils.visible(accountTable);
        return BaseClass.getDriver().findElements(balanceCells).size();
    }

    // ======= Optional Logout =======

    public void logout() {
        WaitUtils.click(logoutLink);
    }

    public boolean isBackOnLogin() {
        return WaitUtils.isVisible(loginBtn);
    }
}