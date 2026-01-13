package testPackage;

import org.testng.annotations.*;
import pages.*;
import utiles.utiles;
import java.io.FileNotFoundException;
import java.io.IOException;
import static org.testng.Assert.*;

/**
 * Test Case: Search Product Functionality
 *
 * Test Steps:
 * 1. Launch browser
 * 2. Navigate to url 'http://automationexercise.com'
 * 3. Verify that home page is visible successfully
 * 4. Click on 'Products' button
 * 5. Verify user is navigated to ALL PRODUCTS page successfully
 * 6. Enter product name in search input and click search button
 * 7. Verify 'SEARCHED PRODUCTS' is visible
 * 8. Verify all the products related to search are visible
 */
@Test(groups = {"product", "smoke"})
public class TC09_SearchProduct{

    /* =========================
       Variables & Page Objects
       ========================= */
    private HomePage homePage;
    private ProductsPage productsPage;
    private ProductDetailsPage productDetailsPage; // optional, can be used if needed
    private utiles utils;

    /* =========================
       Test Case
       ========================= */
    @Test
    public void SearchProduct()  {
        // Navigate to application
        utils.navigateToURL("http://automationexercise.com");


        // Verify Home Page
        assertTrue(homePage.HomePageHeader().contains("Automation"), "Error: HomePage Header not found");
        System.out.println("Home page is visible: " + homePage.HomePageHeader());

        // Click Products Page
        homePage.clickProductsPage();

        // Verify All Products Page
        assertTrue(productsPage.getTitle().contains("ALL PRODUCTS"), "Error: ProductsPage Header not found");
        System.out.println("Products page is visible: " + productsPage.getTitle());

        // Search for product
        productsPage.searchProduct("pink");

        // Verify Searched Products Page
        assertTrue(productsPage.getSearchedProductsHeader().contains("SEARCHED PRODUCTS"), "Error: Searched Products Page Header not found");
        System.out.println("Searched products page is visible: " + productsPage.getSearchedProductsHeader());
    }

    /* =========================
       Before Class
       ========================= */
    @BeforeClass
    public void SetupClass() {
        utils = new utiles();
        utils.initializeBrowser();
        System.out.println("Browser initialized");
    }

    /* =========================
       After Class
       ========================= */
    @AfterClass
    public void TearDownClass() {
        utils.closeBrowser();
        System.out.println("Browser closed");
    }

    /* =========================
       Before Method
       ========================= */
    @BeforeMethod
    public void SetupMethod() {
        homePage = new HomePage(utils);
        productsPage = new ProductsPage(utils);
        System.out.println("Setup method done for TC09");
    }

    /* =========================
       After Method
       ========================= */
    @AfterMethod
    public void TearDownMethod() {
        System.out.println("Tear down method done for TC09");
    }
}
