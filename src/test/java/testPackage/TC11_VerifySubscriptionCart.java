package testPackage;

import org.testng.annotations.*;
import pages.CartPage;
import pages.HomePage;
import utiles.utiles;

import static org.testng.Assert.assertTrue;

/**
 * Test Case: Verify Subscription on Cart Page
 *
 * Test Steps:
 * 1. Launch browser
 * 2. Navigate to url 'http://automationexercise.com'
 * 3. Verify that home page is visible successfully
 * 4. Click 'Cart' button
 * 5. Scroll down to footer
 * 6. Verify text 'SUBSCRIPTION'
 * 7. Enter email address in input and click arrow button
 * 8. Verify success message 'You have been successfully subscribed!' is visible
 */
@Test(groups = {"subscription"})
public class TC11_VerifySubscriptionCart{

    /* =========================
       Variables & Page Objects
       ========================= */
    private utiles utils;
    private CartPage cartPage;
    private HomePage homePage;

    /* =========================
       Test Case
       ========================= */
    @Test
    public void SubsriptionCartPage() {
        // Navigate to application
        utils.navigateToURL("https://automationexercise.com/");


        // Verify Home Page
        assertTrue(homePage.HomePageHeader().contains("Automation"), "Home page header is invisible");
        System.out.println("HomePage Header is visible: " + homePage.HomePageHeader());

        // Scroll to Subscription section in Cart Page
        cartPage.scrollToSubscription();

        // Verify Subscription Header
        assertTrue(cartPage.getSubscriptionHeader().contains("SUBSCRIPTION"), "Subscription header is invisible");
        System.out.println("Subscription Header is visible: " + cartPage.getSubscriptionHeader());

        // Enter email and subscribe
        cartPage.EnterSubscriptionEmail("nancy4_test@mail.com");
        cartPage.clickSubscriptionBtn();

        // Verify Subscription confirmation
        assertTrue(cartPage.getSubscriptionConfirmation().contains("You have been successfully subscribed!"), "Subscription not done");
        System.out.println("Subscription Confirmation is visible: " + cartPage.getSubscriptionConfirmation());
    }

    /* =========================
       Before Class
       ========================= */
    @BeforeClass
    public void beforeClass() {
        utils = new utiles();
        utils.initializeBrowser();
        System.out.println("Browser initialized TC11");
    }

    /* =========================
       After Class
       ========================= */
    @AfterClass
    public void afterClass() {
        utils.closeBrowser();
        System.out.println("Browser closed TC11");
    }

    /* =========================
       Before Method
       ========================= */
    @BeforeMethod
    public void beforeMethod() {
        homePage = new HomePage(utils);
        cartPage = new CartPage(utils);
        System.out.println("Setup done TC11");
    }

    /* =========================
       After Method
       ========================= */
    @AfterMethod
    public void afterMethod() {
        System.out.println("Method tear down TC11");
    }
}
