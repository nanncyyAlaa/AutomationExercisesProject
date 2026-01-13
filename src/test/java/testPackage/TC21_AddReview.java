package testPackage;

import org.testng.annotations.*;
import pages.*;
import utiles.utiles;
import java.io.FileNotFoundException;
import java.io.IOException;
import static org.testng.Assert.*;

/**
 * Test Case: Add Review on Product
 *
 * Test Steps:
 * 1. Launch browser
 * 2. Navigate to url 'https://automationexercise.com/'
 * 3. Verify that home page is visible
 * 4. Click on 'Products' page
 * 5. Verify 'ALL PRODUCTS' page is visible
 * 6. Click on a product (e.g., "Blue Top") to view details
 * 7. Add a review with Name, Email, and Review Message
 * 8. Verify success message 'Thank you for your review' is visible
 */
@Test(groups = {"product"})
public class TC21_AddReview{
    private utiles utils;
    private HomePage homePage;
    private ProductsPage productsPage;
    private ProductDetailsPage productDetailsPage;

    @Test
    public void testAddReview() throws IOException {
        // Step 2: Navigate to Home
        utils.navigateToURL("https://automationexercise.com/");

        assertTrue(homePage.HomePageHeader().contains("Automation"), "Home page is invisible");
        System.out.println("HomePage Header is visible: " + homePage.HomePageHeader());

        // Step 4: Go to Products page
        homePage.clickProductsPage();
        assertTrue(productsPage.getTitle().contains("ALL PRODUCTS"), "Products page header not found");
        System.out.println("Products page is visible");

        // Step 6: Click on product details
        productsPage.productDetails("Blue Top");
        System.out.println("Product details page is visible");

        // Step 7: Add Review
        productDetailsPage.AddReview("Nancy", "nancy@mail.com", "The product is awesome");
        System.out.println("Product is reviewed");

        // Step 8: Verify success message
        assertTrue(productDetailsPage.getSuccessMessage().contains("Thank you for your review"),
                "Product review success message not found");
        System.out.println("Product is successfully reviewed");
    }

    @BeforeClass
    public void setUp() {
        utils = new utiles();
        utils.initializeBrowser();
        System.out.println("Browser initialized TC21");
    }

    @AfterClass
    public void tearDown() {
        utils.closeBrowser();
        System.out.println("Browser closed TC21");
    }

    @BeforeMethod
    public void setUpBeforeMethod() {
        homePage = new HomePage(utils);
        productsPage = new ProductsPage(utils);
        productDetailsPage = new ProductDetailsPage(utils);
        System.out.println("Setup TC21");
    }

    @AfterMethod
    public void tearDownAfterMethod() {
        System.out.println("Tear down TC21");
    }
}
