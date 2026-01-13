package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utiles.utiles;

/**
 * ProductDetailsPage
 * -------------------
 * This class handles:
 * - Product information validation
 * - Adding product to cart
 * - Writing and submitting product reviews
 */
public class ProductDetailsPage {

    /* =========================
       Variables & Constructor
       ========================= */

    private WebDriver driver;
    private utiles utils;

    public ProductDetailsPage(utiles utils) {
        this.utils = utils;
    }

    /* =========================
       Product Information Locators
       ========================= */

    private final By ProductName =
            By.cssSelector(".product-information h2");

    private final By ProductCategory =
            By.xpath("//div[@class='product-information']/p[contains(text(),'Category')]");

    private final By Price =
            By.xpath("//span/span");

    private final By Availability =
            By.xpath("//div[@class='product-information']/p[2]");

    private final By Condition =
            By.xpath("//div[@class='product-information']/p[3]");

    private final By Brand =
            By.xpath("//div[@class='product-information']/p[4]");

    /* =========================
       Cart & Quantity Locators
       ========================= */

    private final By Quantity =
            By.id("quantity");

    private final By AddToCartButton =
            By.cssSelector(".btn.btn-default.cart");

    /* =========================
       Review Section Locators
       ========================= */

    private final By AddReviewHeader =
            By.cssSelector("a[href='#reviews']");

    private final By NameReview =
            By.id("name");

    private final By EmailReview =
            By.id("email");

    private final By Review =
            By.name("review");

    private final By SubmitButton =
            By.id("button-review");

    private final By SuccessMSG =
            By.cssSelector(".alert-success span");

    /* =========================
       Product Information Getters
       ========================= */

    public String getProductName() {
        return utils.getText(ProductName);
    }

    public String getProductCategory() {
        return utils.getText(ProductCategory);
    }

    public String getPrice() {
        return utils.getText(Price);
    }

    public String getAvailability() {
        return utils.getText(Availability);
    }

    public String getCondition() {
        return utils.getText(Condition);
    }

    public String getBrand() {
        return utils.getText(Brand);
    }

    /* =========================
       Cart Actions
       ========================= */

    public void SetQuantity(String quantity) {
        utils.clear(Quantity);
        utils.sendKeys(Quantity, quantity);
    }

    public void clickAddToCartButton() {
        utils.click(AddToCartButton);
    }

    /* =========================
       Review Actions
       ========================= */

    public String getAddReviewHeader() {
        return utils.getText(AddReviewHeader);
    }

    public void enterName(String name) {
        utils.sendKeys(NameReview, name);
    }

    public void enterEmail(String email) {
        utils.sendKeys(EmailReview, email);
    }

    public void enterReview(String review) {
        utils.sendKeys(Review, review);
    }

    public void clickSubmitButton() {
        utils.click(SubmitButton);
    }

    public String getSuccessMessage() {
        return utils.getText(SuccessMSG);
    }

    /* =========================
       Business Flow
       ========================= */

    // Add a review for the product
    public void AddReview(String name, String email, String review) {
        enterName(name);
        enterEmail(email);
        enterReview(review);
        clickSubmitButton();
    }
}
