package testPackage;

import org.testng.annotations.*;
import pages.*;
import utiles.utiles;
import java.io.FileNotFoundException;
import java.io.IOException;
import static org.testng.Assert.*;


@Test(groups = {"ui"})
public class TC25_VerifyScrollUpUsingArrow{

    private utiles utils;
    private HomePage homePage;

    @Test
    public void VerifyScrollUpUsingArrow() {
        // Navigate to home page
        utils.navigateToURL("https://automationexercise.com/");

        assertTrue(homePage.HomePageHeader().contains("Automation"), "Home page is invisible");
        System.out.println("HomePage Header is visible: " + homePage.HomePageHeader());

        // Scroll down to subscription section
        homePage.scrollToSubscription();
        assertTrue(homePage.getSubscriptionHeader().contains("SUBSCRIPTION"), "Subscription header is invisible");
        System.out.println("Subscription Header is visible: " + homePage.getSubscriptionHeader());

        // Click on scroll-up arrow
        homePage.clickscrollUp();
        assertTrue(homePage.HomePageHeader().contains("Automation"), "Home page is invisible after scroll up");
        System.out.println("HomePage Header is visible after scroll up: " + homePage.HomePageHeader());
    }

    @BeforeClass
    public void beforeClass() {
        utils = new utiles();
        utils.initializeBrowser();
        System.out.println("Browser initialized TC25");
    }

    @AfterClass
    public void afterClass() {
        utils.closeBrowser();
        System.out.println("Browser closed TC25");
    }

    @BeforeMethod
    public void beforeMethod() {
        homePage = new HomePage(utils);
        System.out.println("Setup done TC25");
    }

    @AfterMethod
    public void afterMethod() {
        System.out.println("Teardown done TC25");
    }
}
