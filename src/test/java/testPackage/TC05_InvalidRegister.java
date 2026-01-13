package testPackage;

import org.testng.annotations.*;
import pages.*;
import utiles.utiles;
import java.io.FileNotFoundException;
import java.io.IOException;

import static org.testng.Assert.*;

/**
 * Test Case: Invalid Registration
 *
 * Test Steps:
 * 1. Launch browser
 * 2. Navigate to url 'http://automationexercise.com'
 * 3. Verify that home page is visible successfully
 * 4. Click on 'Signup / Login' button
 * 5. Verify 'New User Signup!' is visible
 * 6. Enter name and already registered email address
 * 7. Click 'Signup' button
 * 8. Verify error 'Email Address already exist!' is visible
 */
@Test(groups = {"signup", "negative"})
public class TC05_InvalidRegister {

    /* =========================
       Variables & Page Objects
       ========================= */
    private HomePage homePage;
    private LoginPage loginPage;
    private SignupPage signupPage;
    private utiles utils;

    static InvalidRegisterUser[] users;

    /* =========================
       Data Provider
       ========================= */
    @DataProvider(name = "Data")
    public InvalidRegisterUser[] getUsers() {
        return users;
    }

    /* =========================
       Test Case
       ========================= */
    @Test(dataProvider = "Data")
    public void InvalidRegister(InvalidRegisterUser users) {

        // Navigate to application
        utils.navigateToURL("https://automationexercise.com/");


        // Verify home page header
        assertTrue(homePage.HomePageHeader().contains("Automation"), "the home page is invisible");
        System.out.println("HomePage Header is visible " + homePage.HomePageHeader());

        // Click Signup/Login
        homePage.clickSignupLogin();

        // Verify Signup header
        assertTrue(loginPage.SignupHeader().contains("New User Signup!"), "the signup header is invisible");
        System.out.println("'New User Signup!' is visible");

        // Attempt signup with already registered data
        loginPage.signup(users.SignupName, users.SignupEmail);

        // Verify error message
        assertTrue(loginPage.ErrorSignupMsg().contains("Email Address already exist!"), "Email Address not already exist");
        System.out.println("Email Address already exist");
    }

    /* =========================
       Before Class
       ========================= */
    @BeforeClass
    public void SetupClass() throws IOException {
        utils = new utiles();
        utils.initializeBrowser();

        // Load test data
        users = HelperClass.ReadinvalidLogoutUser("invalidRegister.json");
        System.out.println("Setup done");
    }

    /* =========================
       Before Method
       ========================= */
    @BeforeMethod
    public void SetupMethod() throws IOException {
        homePage = new HomePage(utils);
        loginPage = new LoginPage(utils);
        signupPage = new SignupPage(utils);
        System.out.println("Setup method done");
    }

    /* =========================
       After Method
       ========================= */
    @AfterMethod
    public void TearDownMethod() throws IOException {
        System.out.println("TearDown method done");
    }

    /* =========================
       After Class
       ========================= */
    @AfterClass
    public void TearDownClass() throws IOException {
        utils.closeBrowser();
        System.out.println("TearDown TC05");
    }
}
