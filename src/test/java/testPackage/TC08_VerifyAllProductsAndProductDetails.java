package testPackage;

import org.testng.annotations.*;
import pages.*;
import utiles.utiles;
import java.io.FileNotFoundException;
import java.io.IOException;
import static org.testng.Assert.*;


/**
 * Test Case: Verify All Products Page and Product Details Page
 *
 * Test Steps:
 * 1. Launch browser
 * 2. Navigate to url 'http://automationexercise.com'
 * 3. Verify that home page is visible successfully
 * 4. Click on 'Products' button
 * 5. Verify user is navigated to ALL PRODUCTS page successfully
 * 6. The products list is visible
 * 7. Click on 'View Product' of first product
 * 8. User is landed to product detail page
 * 9. Verify that detail detail is visible: product name, category, price, availability, condition, brand
 */
@Test(groups = {"product", "regression"})
public class TC08_VerifyAllProductsAndProductDetails{

    /* =========================
       Variables & Page Objects
       ========================= */
    private HomePage homePage;
    private ProductsPage productsPage;
    private ProductDetailsPage productDetailsPage;
    private utiles utils;

    /* =========================
       Test Case
       ========================= */
    @Test
    public void VerifyDetails() {
        // Navigate to application
        utils.navigateToURL("http://automationexercise.com");


        // Verify Home Page Header
        assertTrue(homePage.HomePageHeader().contains("Automation"), "Error: HomePage Header not found");
        System.out.println("Home page is visible: " + homePage.HomePageHeader());

        // Click Products Page
        homePage.clickProductsPage();

        // Verify All Products Page
        assertTrue(productsPage.getTitle().contains("ALL PRODUCTS"), "Error: ProductsPage Header not found");
        System.out.println("Products page is visible: " + productsPage.getTitle());

        // Click a specific product to view details
        productsPage.productDetails("Blue Top");
        System.out.println("Navigated to Product Details Page");

        // Verify Product Details
        assertTrue(productDetailsPage.getProductName().contains("Blue Top"), "Error: Product name not found");
        assertTrue(productDetailsPage.getProductCategory().contains("Category"), "Error: Product category not found");
        assertTrue(productDetailsPage.getPrice().contains("Rs."), "Error: Product price not found");
        assertTrue(productDetailsPage.getAvailability().contains("Availability"), "Error: Product availability not found");
        assertTrue(productDetailsPage.getCondition().contains("Condition"), "Error: Product condition not found");
        assertTrue(productDetailsPage.getBrand().contains("Brand"), "Error: Product brand not found");

        System.out.println("All product details are visible and verified");
    }

    /* =========================
       Before Class
       ========================= */
    @BeforeClass
    public void SetupClass() {
        utils = new utiles();
        utils.initializeBrowser();
        System.out.println("Setup done TC08");
    }

    /* =========================
       After Class
       ========================= */
    @AfterClass
    public void TearDownClass() {
        utils.closeBrowser();
        System.out.println("TearDown done TC08");
    }

    /* =========================
       Before Method
       ========================= */
    @BeforeMethod
    public void SetupMethod() {
        homePage = new HomePage(utils);
        productsPage = new ProductsPage(utils);
        productDetailsPage = new ProductDetailsPage(utils);
        System.out.println("Setup method done TC08");
    }

    /* =========================
       After Method
       ========================= */
    @AfterMethod
    public void TearDownMethod() {
        System.out.println("TearDown method done TC08");
    }
}
