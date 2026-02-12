package stepdefinitions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pages.BillPayPage;

public class BillPaySteps {

    private final BillPayPage billPayPage = new BillPayPage();

    @When("user navigates to bill pay page")
    public void user_navigates_to_bill_pay_page() {
        billPayPage.openBillPay();
        Assert.assertTrue(billPayPage.isBillPayPageOpen(), "Bill Pay page not opened");
    }

    @Then("bill pay page should be displayed")
    public void bill_pay_page_should_be_displayed() {
        Assert.assertTrue(billPayPage.isBillPayPageOpen(), "Bill Pay page not opened");
    }

    @When("user pays bill with valid details")
    public void user_pays_bill_with_valid_details() {
        billPayPage.fillPayeeDetails(
                "Girish Payee",
                "1 Main Street",
                "Bangalore",
                "KA",
                "560001",
                "9999999999"
        );

        billPayPage.fillPaymentDetails(
                "12345",   // payee account
                "12345",   // verify account
                "10",      // amount
                0          // from account dropdown index
        );

        billPayPage.submit();
    }

    @When("user pays bill with invalid details")
    public void user_pays_bill_with_invalid_details() {
        // invalid: empty name/address + mismatched verify + non-numeric amount
        billPayPage.fillPayeeDetails(
                "",        // name empty
                "",        // address empty
                "Bangalore",
                "KA",
                "560001",
                "9999999999"
        );

        billPayPage.fillPaymentDetails(
                "12345",
                "99999",   // mismatch
                "abc",     // invalid amount
                0
        );

        billPayPage.submit();
    }

    @Then("bill payment confirmation message should be displayed")
    public void bill_payment_confirmation_message_should_be_displayed() {
        Assert.assertTrue(
                billPayPage.isSuccessVisible(),
                "Bill payment NOT successful.\nDetails:\n" + billPayPage.getMessageText()
        );
    }

    @Then("bill payment error message should be displayed")
    public void bill_payment_error_message_should_be_displayed() {
        Assert.assertTrue(
                billPayPage.isErrorVisible(),
                "Expected error, but none displayed.\nDetails:\n" + billPayPage.getMessageText()
        );
    }
}