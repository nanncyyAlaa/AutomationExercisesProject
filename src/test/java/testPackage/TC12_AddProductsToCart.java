package testPackage;

import org.testng.annotations.*;
import pages.*;
import utiles.utiles;
import java.io.FileNotFoundException;
import java.io.IOException;
import static org.testng.Assert.*;

/**
 * Test Case: Add Products to Cart
 *
 * Test Steps:
 * 1. Launch browser
 * 2. Navigate to url 'http://automationexercise.com'
 * 3. Verify that home page is visible successfully
 * 4. Click 'Products' button
 * 5. Hover over first product and click 'Add to cart'
 * 6. Click 'Continue Shopping' button
 * 7. Hover over second product and click 'Add to cart'
 * 8. Click 'View Cart' button
 * 9. Verify both products are added to Cart
 * 10. Verify their prices, quantity and total price
 */
@Test(groups = {"cart", "smoke"})
public class TC12_AddProductsToCart{
    private HomePage homePage;
    private utiles utils;
    private CartPage cartPage;
    private ProductsPage productsPage;

    /* =========================
       Test Case
       ========================= */
    @Test
    public void AddProductsToCart() {
        // Navigate to site
        utils.navigateToURL("https://automationexercise.com/");


        // Verify Home Page
        assertTrue(homePage.HomePageHeader().contains("Automation"), "Home page is invisible");
        System.out.println("HomePage Header is visible: " + homePage.HomePageHeader());

        // Navigate to Products Page
        homePage.clickProductsPage();
        assertTrue(productsPage.getTitle().contains("ALL PRODUCTS"), "ProductsPage Header not found");
        System.out.println("Products page is visible");

        // Add first product
        productsPage.clickAddToCart("Blue Top");
        System.out.println("First Product is added to cart");
        productsPage.clickContinueButton();

        // Add second product
        productsPage.clickAddToCart("Stylish Dress");
        System.out.println("Second Product is added to cart");

        // View Cart
        productsPage.clickViewCartButton();

        // Verify products in cart
        assertTrue(cartPage.getproductNames(0).contains("Blue Top"), "First product not found");
        assertTrue(cartPage.getproductNames(1).contains("Stylish Dress"), "Second product not found");
        System.out.println("Products are visible in cart");

        // Verify prices
        assertTrue(cartPage.getPrices(0).contains("Rs. 500"), "First product price is incorrect");
        assertTrue(cartPage.getPrices(1).contains("Rs. 1500"), "Second product price is incorrect");

        // Verify quantities
        assertTrue(cartPage.getQuantity(0).contains("1"), "First product quantity is incorrect");
        assertTrue(cartPage.getQuantity(1).contains("1"), "Second product quantity is incorrect");

        // Verify totals
        assertTrue(cartPage.getTotal(0).contains("Rs. 500"), "First product total is incorrect");
        assertTrue(cartPage.getTotal(1).contains("Rs. 1500"), "Second product total is incorrect");

        System.out.println("Products info verified successfully");
    }

    /* =========================
       Before / After Class
       ========================= */
    @BeforeClass
    public void beforeClass() {
        utils = new utiles();
        utils.initializeBrowser();
        System.out.println("Browser initialized TC12");
    }

    @AfterClass
    public void afterClass() {
        utils.closeBrowser();
        System.out.println("Browser closed TC12");
    }

    /* =========================
       Before / After Method
       ========================= */
    @BeforeMethod
    public void beforeMethod() {
        homePage = new HomePage(utils);
        cartPage = new CartPage(utils);
        productsPage = new ProductsPage(utils);
        System.out.println("Setup done TC12");
    }

    @AfterMethod
    public void afterMethod() {
        System.out.println("Teardown done TC12");
    }
}
