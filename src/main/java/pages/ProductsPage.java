package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import utiles.utiles;

import java.util.ArrayList;
import java.util.List;

/**
 * ProductsPage
 * -------------
 * This class handles:
 * - Viewing all products
 * - Searching for products
 * - Adding products to cart
 * - Navigating to product details
 * - Validating searched products
 */
public class ProductsPage {

    /* =========================
       Variables & Constructor
       ========================= */

    private utiles utils;

    public ProductsPage(utiles utiles) {
        this.utils = utiles;
    }

    /* =========================
       Product Page Locators
       ========================= */

    private final By ProductName =
            By.cssSelector(".productinfo p");

    private final By searchBar =
            By.cssSelector("input[name='search']");

    private final By searchButton =
            By.cssSelector(".btn.btn-default.btn-lg");

    private final By searchedItems =
            By.cssSelector(".product-image-wrapper");

    private final By AllProductsHeader =
            By.xpath("//h2[contains(text(),'All Products')]");

    private final By SearchedProductsHeader =
            By.xpath("//h2[contains(text(),'Searched')]");

    private final By ContinueButton =
            By.cssSelector(".btn.btn-success");

    private final By AddToCartButton =
            By.cssSelector("a[href='/view_cart'] u");

    private final By BrandsHeader =
            By.cssSelector(".brands_products h2");

    /* =========================
       Dynamic Locators
       ========================= */

    private By ViewProductLink(String productName) {
        return By.xpath("//p[contains(text(),'" + productName + "')]/following::a[contains(text(),'View Product')][1]");
    }

    private By AddToCart(String productName) {
        return By.xpath("//div[contains(@class,'productinfo')]/p[text()='" + productName + "']/following-sibling::a");
    }

    /* =========================
       Product Data Methods
       ========================= */

    public String getProductName(int index) {
        return utils.findElements(ProductName).get(index).getText();
    }

    /* =========================
       Search Actions
       ========================= */

    public void searchProduct(String productName) {
        utils.sendKeys(searchBar, productName);
        utils.click(searchButton);
    }

    public int getNumberOfSeachedProducts() {
        List<WebElement> AllProducts = utils.findElements(searchedItems);
        return AllProducts.size();
    }

    public List<String> getSearchedProductNames() {
        List<WebElement> products = utils.findElements(ProductName);
        List<String> productNames = new ArrayList<>();

        for (WebElement product : products) {
            productNames.add(product.getText());
        }
        return productNames;
    }

    /* =========================
       Cart Actions
       ========================= */

    public void clickAddToCart(String productName) {
        utils.scrollToElement(ViewProductLink(productName));
        utils.hover(AddToCart(productName));
        utils.click(AddToCart(productName));
    }

    public void clickContinueButton() {
        utils.click(ContinueButton);
    }

    public void clickViewCartButton() {
        utils.click(AddToCartButton);
    }

    public void addAllProductsToCart(List<String> allProducts) {
        for (String product : allProducts) {
            clickAddToCart(product);
            clickContinueButton();
        }
    }

    /* =========================
       Navigation & Validation
       ========================= */

    public void productDetails(String productName) {
        utils.scrollToElement(ViewProductLink("Stylish Dress"));
        utils.click(ViewProductLink(productName));
    }

    public String getTitle() {
        return utils.getText(AllProductsHeader);
    }

    public String getSearchedProductsHeader() {
        return utils.getText(SearchedProductsHeader);
    }

    public String getBrandsHeader() {
        return utils.getText(BrandsHeader);
    }
}
