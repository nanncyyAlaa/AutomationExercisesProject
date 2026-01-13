package testPackage;

import org.testng.annotations.*;
import pages.*;
import utiles.utiles;
import java.io.FileNotFoundException;
import java.io.IOException;
import static org.testng.Assert.*;

/**
 * Test Case: Verify Subscription on Home Page
 *
 * Test Steps:
 * 1. Launch browser
 * 2. Navigate to url 'http://automationexercise.com'
 * 3. Verify that home page is visible successfully
 * 4. Scroll down to footer
 * 5. Verify text 'SUBSCRIPTION'
 * 6. Enter email address in input and click arrow button
 * 7. Verify success message 'You have been successfully subscribed!' is visible
 */
@Test(groups = {"subscription"})
public class TC10_SubsriptionHomePage{

    /* =========================
       Variables & Page Objects
       ========================= */
    private utiles utils;
    private HomePage homePage;

    /* =========================
       Test Case
       ========================= */
    @Test
    public void SubsriptionHomePage() {
        // Navigate to application
        utils.navigateToURL("https://automationexercise.com");


        // Verify Home Page
        assertTrue(homePage.HomePageHeader().contains("Automation"), "Home page header is not visible");
        System.out.println("HomePage Header is visible: " + homePage.HomePageHeader());

        // Scroll to Subscription section
        homePage.scrollToSubscription();

        // Verify Subscription Header
        assertTrue(homePage.getSubscriptionHeader().contains("SUBSCRIPTION"), "Subscription header is invisible");
        System.out.println("Subscription Header is visible: " + homePage.getSubscriptionHeader());

        // Enter email and subscribe
        homePage.EnterSubscriptionEmail("nancy4_test@mail.com");
        homePage.clickSubscriptionBtn();

        // Verify Subscription confirmation
        assertTrue(homePage.getSubscriptionConfirmation().contains("You have been successfully subscribed!"), "Subscription confirmation not visible");
        System.out.println("Subscription Confirmation is visible: " + homePage.getSubscriptionConfirmation());
    }

    /* =========================
       Before Class
       ========================= */
    @BeforeClass
    public void beforeClass() {
        utils = new utiles();
        utils.initializeBrowser();
        System.out.println("Browser initialized TC10");
    }

    /* =========================
       After Class
       ========================= */
    @AfterClass
    public void afterClass() {
        utils.closeBrowser();
        System.out.println("Browser closed TC10");
    }

    /* =========================
       Before Method
       ========================= */
    @BeforeMethod
    public void beforeMethod() {
        homePage = new HomePage(utils);
        System.out.println("Setup done TC10");
    }

    /* =========================
       After Method
       ========================= */
    @AfterMethod
    public void afterMethod() {
        System.out.println("Method tear down TC10");
    }
}
