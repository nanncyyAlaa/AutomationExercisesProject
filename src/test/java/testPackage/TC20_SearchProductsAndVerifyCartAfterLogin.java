package testPackage;

import org.testng.annotations.*;
import pages.*;
import utiles.utiles;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;

import static org.testng.Assert.*;

/**
 * Test Case: Search Products and Verify Cart After Login
 *
 * Test Steps:
 * 1. Launch browser
 * 2. Navigate to url 'https://automationexercise.com/'
 * 3. Verify that home page is visible
 * 4. Click on 'Products' page
 * 5. Verify 'ALL PRODUCTS' page is visible
 * 6. Search for product 'white'
 * 7. Verify 'SEARCHED PRODUCTS' page is visible
 * 8. Get all searched products
 * 9. Add all searched products to cart
 * 10. Go to Cart page and verify products are added
 * 11. Click 'Signup / Login' and log in with valid credentials
 * 12. Verify 'Logged in as username' is visible
 * 13. Go to Cart page and verify products are still in the cart
 */
@Test(groups = {"cart", "regression"})
public class TC20_SearchProductsAndVerifyCartAfterLogin {
    private utiles utils;
    private HomePage homePage;
    private ProductsPage productsPage;
    private LoginPage loginPage;
    private CartPage cartPage;

    @Test
    public void testSearchProductsAndVerifyCartAfterLogin() {
        // Step 2: Navigate to Home
        utils.navigateToURL("https://automationexercise.com/");

        assertTrue(homePage.HomePageHeader().contains("Automation"), "Home page is invisible");
        System.out.println("HomePage Header is visible: " + homePage.HomePageHeader());

        // Step 4: Go to Products page
        homePage.clickProductsPage();
        assertTrue(productsPage.getTitle().contains("ALL PRODUCTS"), "Products page header not found");
        System.out.println("Products page is visible");

        // Step 6: Search for product
        productsPage.searchProduct("white");
        assertTrue(productsPage.getSearchedProductsHeader().contains("SEARCHED PRODUCTS"), "Searched Products header not found");
        System.out.println("Searched products page is visible");

        // Step 7: Get searched products
        List<String> searchedProducts = productsPage.getSearchedProductNames();
        assertTrue(searchedProducts.size() > 0, "No products found");

        // Step 8: Add all searched products to cart
        productsPage.addAllProductsToCart(searchedProducts);

        // Step 9: Go to Cart and verify
        homePage.clickCart();
        List<String> cartProducts = cartPage.getAllCartProductNames();
        assertTrue(cartProducts.containsAll(searchedProducts), "Products missing in cart");

        // Step 11: Login
        homePage.clickSignupLogin();
        loginPage.login("nancy_test3@mail.com", "123456");
        System.out.println("Login done");
        assertTrue(homePage.getLogInText().contains("Logged in as"), "Logged in as is invisible");
        System.out.println("Logged in as is visible: " + homePage.getLogInText());

        // Step 13: Go to Cart and verify products persist after login
        homePage.clickCart();
        cartProducts = cartPage.getAllCartProductNames(); // refresh cart products after login
        assertTrue(cartProducts.containsAll(searchedProducts), "Products missing in cart after login");
    }

    @BeforeClass
    public void setUp() {
        utils = new utiles();
        utils.initializeBrowser();
        System.out.println("Browser initialized TC20");
    }

    @AfterClass
    public void tearDown() {
        utils.closeBrowser();
        System.out.println("Browser closed TC20");
    }

    @BeforeMethod
    public void setUpBeforeMethod() throws Exception {
        homePage = new HomePage(utils);
        productsPage = new ProductsPage(utils);
        cartPage = new CartPage(utils);
        loginPage = new LoginPage(utils);
        System.out.println("Setup TC20");
    }

    @AfterMethod
    public void tearDownAfterMethod() throws Exception {
        System.out.println("Tear down TC20");
    }
}
