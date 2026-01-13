package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utiles.utiles;

/**
 * PlaceOrderPage
 * ----------------
 * This class handles:
 * - Entering payment information
 * - Submitting the order
 * - Validating successful order placement
 * - Downloading invoice
 */
public class PlaceOrderPage {

    /* =========================
       Variables & Constructor
       ========================= */

    private utiles utils;
    private WebDriver driver;

    public PlaceOrderPage(utiles utils) {
        this.utils = utils;
    }

    /* =========================
       Payment Form Locators
       ========================= */

    private final By NameOnCard =
            By.name("name_on_card");

    private final By CardNumber =
            By.name("card_number");

    private final By CVC =
            By.name("cvc");

    private final By ExpirationM =
            By.name("expiry_month");

    private final By ExpirationY =
            By.name("expiry_year");

    private final By confirmBtn =
            By.id("submit");

    /* =========================
       Order Confirmation Locators
       ========================= */

    private final By SuccessMSG =
            By.cssSelector(".col-sm-9 p");

    private final By DownloadInvoice =
            By.cssSelector(".btn.check_out");

    /* =========================
       Payment Actions
       ========================= */

    // Click submit / confirm order button
    public void clickSubmitButton() {
        utils.click(confirmBtn);
    }

    // Click Download Invoice button
    public void clickDownloadInvoice() {
        utils.click(DownloadInvoice);
    }

    /* =========================
       Payment Form Inputs
       ========================= */

    public void EnterNamePayment(String nameOnCard) {
        utils.sendKeys(NameOnCard, nameOnCard);
    }

    public void EnterCardNumber(String cardNumber) {
        utils.sendKeys(CardNumber, cardNumber);
    }

    public void EnterCVC(String cvc) {
        utils.sendKeys(CVC, cvc);
    }

    public void EnterExpirationMonth(String month) {
        utils.sendKeys(ExpirationM, month);
    }

    public void EnterExpirationYear(String year) {
        utils.sendKeys(ExpirationY, year);
    }

    /* =========================
       Validations
       ========================= */

    public String getSuccessMessage() {
        return utils.getText(SuccessMSG);
    }

    /* =========================
       Business Flow
       ========================= */

    // Complete payment process
    public void EnterPaymentInfo(
            String namePayment,
            String cardNumber,
            String cvc,
            String expiryMonth,
            String expiryYear) {

        EnterNamePayment(namePayment);
        EnterCardNumber(cardNumber);
        EnterCVC(cvc);
        EnterExpirationMonth(expiryMonth);
        EnterExpirationYear(expiryYear);
        clickSubmitButton();
    }
}
