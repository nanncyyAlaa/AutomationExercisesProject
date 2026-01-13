package testPackage;

import org.testng.annotations.*;
import pages.*;
import utiles.utiles;
import java.io.FileNotFoundException;
import java.io.IOException;
import static org.testng.Assert.*;

/**
 * Test Case: Verify Product Quantity in Cart
 *
 * Test Steps:
 * 1. Launch browser
 * 2. Navigate to url 'http://automationexercise.com'
 * 3. Verify that home page is visible successfully
 * 4. Click 'View Product' for any product on home page
 * 5. Verify product detail is opened
 * 6. Increase quantity to 4
 * 7. Click 'Add to cart' button
 * 8. Click 'View Cart' button
 * 9. Verify that product is displayed in cart page with exact quantity
 */
@Test(groups = {"cart"})
public class TC13_VerifyProductQuantity{
    private utiles utils;
    private HomePage homePage;
    private ProductsPage productsPage;
    private ProductDetailsPage productDetailsPage;
    private CartPage cartPage;

    @Test
    public void VerifyProductQuantity() {
        // Navigate to site
        utils.navigateToURL("https://automationexercise.com/");


        // Verify Home Page
        assertTrue(homePage.HomePageHeader().contains("Automation"), "Home page is invisible");
        System.out.println("HomePage Header is visible: " + homePage.HomePageHeader());

        // Navigate to Products Page
        homePage.clickProductsPage();
        assertTrue(productsPage.getTitle().contains("ALL PRODUCTS"), "ProductsPage Header not found");
        System.out.println("Products page is visible");

        // Go to Product Details
        productsPage.productDetails("Blue Top");
        assertTrue(productDetailsPage.getProductName().contains("Blue Top"), "ProductDetailsPage product name not found");
        System.out.println("Product details page for 'Blue Top' is visible");

        // Set Quantity
        productDetailsPage.SetQuantity("4");
        System.out.println("Quantity set to 4");

        // Add to Cart
        productDetailsPage.clickAddToCartButton();
        System.out.println("Product added to cart");

        // View Cart
        productsPage.clickViewCartButton();
        assertTrue(cartPage.getQuantity(0).contains("4"), "Product quantity not correct in cart");
        System.out.println("Cart page shows correct quantity");
    }

    @BeforeClass
    public void beforeClass() {
        utils = new utiles();
        utils.initializeBrowser();
        System.out.println("Browser initialized TC13");
    }

    @AfterClass
    public void afterClass() {
        utils.closeBrowser();
        System.out.println("Browser closed TC13");
    }

    @BeforeMethod
    public void beforeMethod() {
        homePage = new HomePage(utils);
        productsPage = new ProductsPage(utils);
        productDetailsPage = new ProductDetailsPage(utils);
        cartPage = new CartPage(utils);
        System.out.println("Setup done TC13");
    }

    @AfterMethod
    public void afterMethod() {
        System.out.println("Teardown done TC13");
    }
}
