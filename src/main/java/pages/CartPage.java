package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import utiles.utiles;

import java.util.ArrayList;
import java.util.List;

/**
 * CartPage
 * ----------
 * This class represents all actions and validations related to:
 * - Shopping Cart
 * - Checkout
 * - Address Details
 * - Subscription section
 */
public class CartPage {

    /* =========================
       Variables & Constructor
       ========================= */

    private utiles utils;

    public CartPage(utiles utils) {
        this.utils = utils;
    }

    /* =========================
       Cart Page Locators
       ========================= */

    private final By cartHeader = By.xpath("//li[contains(text(),'Shopping')]");
    private final By cartRows = By.cssSelector("#cart_info_table tbody tr");

    private final By ProductName =
            By.cssSelector("#cart_info_table tbody tr .cart_description a");

    private final By prices =
            By.cssSelector("#cart_info_table tbody tr .cart_price p");

    private final By Quantity =
            By.cssSelector("#cart_info_table tbody tr .cart_quantity .disabled");

    private final By total =
            By.cssSelector("#cart_info_table tbody tr .cart_total p");

    private final By Remove =
            By.cssSelector("#cart_info_table tbody tr .cart_delete i");

    private final By ProceedToCheckout =
            By.cssSelector("a.check_out");

    private final By EmptyCart =
            By.id("empty_cart");

    /* =========================
       Checkout & Address Locators
       ========================= */

    private final By AddressDetailsHeader =
            By.xpath("//h2[contains(text(),'Address')]");

    private final By Address1 =
            By.xpath("//li[contains(@class,'address_address1')]/following-sibling::li");

    private final By Address1Billing =
            By.xpath("//ul[@id='address_invoice']//li[contains(@class,'address_address1')]/following-sibling::li");

    private final By ReviewYourOrderHeader =
            By.xpath("//h2[contains(text(),'Review')]");

    private final By AddComment =
            By.name("message");

    private final By placeOrderButton =
            By.cssSelector(".btn.check_out");

    /* =========================
       Subscription Locators
       ========================= */

    private final By SubscriptionHeader =
            By.xpath("//h2[contains(text(),'Subscription')]");

    private final By SubscriptionEmail =
            By.id("susbscribe_email");

    private final By SubscriptionBtn =
            By.id("subscribe");

    private final By SubscriptionConfirmation =
            By.cssSelector("div.alert-success");

    /* =========================
       Cart Page Methods
       ========================= */

    // Get cart header text
    public String getCartHeader() {
        return utils.getText(cartHeader);
    }

    // Get number of products in cart
    public int getRowsCount() {
        List<WebElement> rows = utils.findElements(cartRows);
        return rows.size();
    }

    // Get product name by index
    public String getproductNames(int index) {
        return utils.findElements(ProductName).get(index).getText();
    }

    // Get product price by index
    public String getPrices(int index) {
        return utils.findElements(prices).get(index).getText();
    }

    // Get product quantity by index
    public String getQuantity(int index) {
        return utils.findElements(Quantity).get(index).getText();
    }

    // Get product total price by index
    public String getTotal(int index) {
        return utils.findElements(total).get(index).getText();
    }

    // Remove product from cart by index
    public void getRemove(int index) {
        utils.findElements(Remove).get(index).click();
    }

    // Get empty cart message
    public String getEmptyCart() {
        return utils.getText(EmptyCart);
    }

    // Get all product names in cart
    public List<String> getAllCartProductNames() {
        List<WebElement> productElements = utils.findElements(ProductName);
        List<String> productNames = new ArrayList<>();

        for (WebElement product : productElements) {
            productNames.add(product.getText());
        }
        return productNames;
    }

    // Click Proceed To Checkout
    public void getProceedToCheckout() {
        utils.click(ProceedToCheckout);
    }

    /* =========================
       Address & Order Review Methods
       ========================= */

    public String getAddressDetailsHeader() {
        return utils.getText(AddressDetailsHeader);
    }

    public String getAddress1() {
        return utils.getText(Address1);
    }

    public String getAddress1Billing() {
        return utils.getText(Address1Billing);
    }

    public String getReviewYourOrderHeader() {
        return utils.getText(ReviewYourOrderHeader);
    }

    public void getAddComment(String message) {
        utils.sendKeys(AddComment, message);
    }

    public void clickPlaceOrderButton() {
        utils.click(placeOrderButton);
    }

    /* =========================
       Subscription Methods
       ========================= */

    public String getSubscriptionHeader() {
        return utils.getText(SubscriptionHeader);
    }

    public void EnterSubscriptionEmail(String email) {
        utils.sendKeys(SubscriptionEmail, email);
    }

    public void clickSubscriptionBtn() {
        utils.click(SubscriptionBtn);
    }

    public String getSubscriptionConfirmation() {
        return utils.getText(SubscriptionConfirmation);
    }

    public void scrollToSubscription() {
        utils.scrollToElement(SubscriptionHeader);
    }

}
