package testPackage;

import org.testng.annotations.*;
import pages.*;
import utiles.utiles;
import java.io.FileNotFoundException;
import java.io.IOException;
import static org.testng.Assert.*;

/**
 * Test Case: Add product to Cart from Recommended Items
 *
 * Test Steps:
 * 1. Launch browser
 * 2. Navigate to url 'https://automationexercise.com/'
 * 3. Verify that home page is visible
 * 4. Scroll to 'RECOMMENDED ITEMS' section
 * 5. Verify 'RECOMMENDED ITEMS' header is visible
 * 6. Click 'Add to cart' on a recommended product (e.g., "Blue Top")
 * 7. Click 'View Cart' button
 * 8. Verify that the product is visible in the cart
 */
@Test(groups = {"cart"})
public class TC22_AddToCartFromRecommendedItems{
    private utiles utils;
    private HomePage homePage;
    private CartPage cartPage;

    @Test
    public void testAddToCartFromRecommendedItems() {
        // Step 2: Navigate to home page
        utils.navigateToURL("https://automationexercise.com/");

        assertTrue(homePage.HomePageHeader().contains("Automation"), "Home page is invisible");
        System.out.println("HomePage Header is visible: " + homePage.HomePageHeader());

        // Step 4 & 5: Verify Recommended Items section
        assertTrue(homePage.getRecommendedHeader().contains("RECOMMENDED ITEMS"), "Recommended header is invisible");
        System.out.println("Recommended header is visible: " + homePage.getRecommendedHeader());

        // Step 6: Add product to cart
        homePage.clickAddToCart("Blue Top");

        // Step 7: View cart
        homePage.clickViewCartButton();

        // Step 8: Verify product in cart
        assertTrue(cartPage.getproductNames(0).contains("Blue Top"), "Error: Product not found in cart");
        System.out.println("Product is visible in cart: Blue Top");
    }

    @BeforeClass
    public void setUp(){
        utils = new utiles();
        utils.initializeBrowser();
        System.out.println("Browser initialized TC22");
    }

    @AfterClass
    public void tearDown(){
        utils.closeBrowser();
        System.out.println("Browser closed TC22");
    }

    @BeforeMethod
    public void setUpBeforeMethod() {
        homePage = new HomePage(utils);
        cartPage = new CartPage(utils);
        System.out.println("Setup TC22");
    }

    @AfterMethod
    public void tearDownAfterMethod()  {
        System.out.println("Tear down TC22");
    }
}
