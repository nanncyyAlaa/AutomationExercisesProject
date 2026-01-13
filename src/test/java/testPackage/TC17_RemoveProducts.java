package testPackage;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.*;
import utiles.utiles;
import org.testng.annotations.*;
import pages.*;
import utiles.utiles;
import java.io.FileNotFoundException;
import java.io.IOException;
import static org.testng.Assert.*;

/**
 * Test Case: Remove Products from Cart
 *
 * Test Steps:
 * 1. Launch browser
 * 2. Navigate to url 'https://automationexercise.com/'
 * 3. Verify that home page is visible
 * 4. Add product 'Sleeveless Dress' to Cart
 * 5. Click 'View Cart' button
 * 6. Verify 'Shopping Cart' page is visible
 * 7. Remove product from Cart
 * 8. Verify that 'Cart is empty!' message is displayed
 */

@Test(groups = {"cart"})
public class TC17_RemoveProducts{
    private utiles utils;
    private HomePage homePage;
    private CartPage cartPage;

    @Test
    public void RemoveProducts() {
        // Navigate to Home
        utils.navigateToURL("https://automationexercise.com/");

        assertTrue(homePage.HomePageHeader().contains("Automation"),"Home page header not found");
        System.out.println("Home page is visible: " + homePage.HomePageHeader());

        // Add product to Cart
        homePage.clickAddToCart("Sleeveless Dress");
        homePage.clickViewCartButton();
        assertTrue(cartPage.getCartHeader().contains("Shopping Cart"), "Cart page is invisible");
        System.out.println("CartPage Header is visible: " + cartPage.getCartHeader());

        // Remove product
        cartPage.getRemove(0);
        assertTrue(cartPage.getEmptyCart().contains("Cart is empty!"), "Cart is not empty");
        System.out.println("Product removed, Cart is empty");
    }

    @BeforeClass
    public void beforeClass(){
        utils = new utiles();
        utils.initializeBrowser();
        System.out.println("Browser initialised TC17");
    }

    @AfterClass
    public void afterClass(){
        utils.closeBrowser();
        System.out.println("Browser closed TC17");
    }

    @BeforeMethod
    public void beforeMethod(){
        homePage = new HomePage(utils);
        cartPage = new CartPage(utils);
        System.out.println("Setup done TC17");
    }

    @AfterMethod
    public void afterMethod(){
        System.out.println("Teardown done TC17");
    }
}
