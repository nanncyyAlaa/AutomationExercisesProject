package testPackage;

import org.testng.annotations.*;
import pages.*;
import utiles.utiles;
import java.io.FileNotFoundException;
import java.io.IOException;
import static org.testng.Assert.*;

/**
 * Test Case: Verify Test Cases Page
 *
 * Test Steps:
 * 1. Launch browser
 * 2. Navigate to url 'http://automationexercise.com'
 * 3. Verify that home page is visible successfully
 * 4. Click on 'Test Cases' button
 * 5. Verify user is navigated to test cases page successfully
 */
@Test(groups = {"regression"})
public class TC07_VerifyTestcasesPage{

    /* =========================
       Variables & Page Objects
       ========================= */
    private HomePage homePage;
    private utiles utils;

    /* =========================
       Test Case
       ========================= */
    @Test
    public void verifyTestcasesPage() {
        // Navigate to application
        utils.navigateToURL("http://automationexercise.com");


        // Verify Home Page Header
        assertTrue(homePage.HomePageHeader().contains("Automation"), "Error: HomePage Header not found");
        System.out.println("Home page is visible: " + homePage.HomePageHeader());

        // Click on Test Cases navigation
        homePage.clickTestcases();

        // Verify Test Cases Page Header
        assertTrue(homePage.getTestcasesPage().contains("TEST CASES"), "Test Cases Page not found");
        System.out.println("Testcases page is visible: " + homePage.getTestcasesPage());
    }

    /* =========================
       Before Class
       ========================= */
    @BeforeClass
    public void SetupClass() {
        utils = new utiles();
        utils.initializeBrowser();
        System.out.println("Setup done TC07");
    }

    /* =========================
       After Class
       ========================= */
    @AfterClass
    public void TearDownClass() {
        utils.closeBrowser();
        System.out.println("TearDown done TC07");
    }

    /* =========================
       Before Method
       ========================= */
    @BeforeMethod
    public void SetupMethod() {
        homePage = new HomePage(utils);
        System.out.println("Setup method done TC07");
    }

    /* =========================
       After Method
       ========================= */
    @AfterMethod
    public void TearDownMethod() {
        System.out.println("TearDown method done TC07");
    }
}
