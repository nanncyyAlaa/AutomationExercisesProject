package testPackage;

import org.testng.Assert.*;
import java.io.FileNotFoundException;

import org.testng.annotations.*;
import utiles.utiles;
import pages.*;

import static org.testng.Assert.*;
/**
 * Test Case: Valid Login
 *
 * 1. Launch browser
 * 2. Navigate to url 'http://automationexercise.com'
 * 3. Verify that home page is visible successfully
 * 4. Click on 'Signup / Login' button
 * 5. Verify 'Login to your account' is visible
 * 6. Enter correct email address and password
 * 7. Click 'login' button
 * 8. Verify that 'Logged in as username' is visible
 * 9. Click 'Delete Account' button
 * 10. Verify that 'ACCOUNT DELETED!' is visible
 */
@Test(groups = {"login", "smoke", "regression"})
public class TC02_ValidLogin {

    /* =========================
       Variables & Page Objects
       ========================= */
    private utiles utils;
    private HomePage homePage;
    private SignupPage signupPage;
    private LoginPage loginPage;

    static validLoginUsers[] users;

    /* =========================
       Data Provider
       ========================= */
    @DataProvider(name = "correctData")
    public validLoginUsers[] data() {
        return users;
    }

    /* =========================
       Test Case
       ========================= */
    @Test(dataProvider = "correctData")
    public void validLogin(validLoginUsers users) {

        // Navigate to application
        utils.navigateToURL("https://automationexercise.com/");


        // Verify home page
        assertTrue(homePage.HomePageHeader().contains("Automation"), "home page header not found");
        System.out.println("home page is visible " + homePage.HomePageHeader());

        // Click Signup/Login
        homePage.clickSignupLogin();

        // Verify Login page header
        assertTrue(loginPage.LoginHeader().contains("Login to your account"), "login header not found");
        System.out.println("login page is visible " + loginPage.LoginHeader());

        // Perform login
        loginPage.login(users.SignInEmail, users.SignInPassword);
        System.out.println("login done");

        // Verify logged in user
        assertTrue(homePage.getLogInText().contains("Logged in as"), "logged in as is invisible");
        System.out.println("logged in as is visible " + homePage.getLogInText());

        // Optional: Delete account if needed
        // homePage.clickDeleteAccount();
        // System.out.println("delete account");
        // assertTrue(homePage.getAccountDeletedText().contains("ACCOUNT DELETED!"), "Account Deleted is invisible");
        // System.out.println("account deleted successfully");
    }

    /* =========================
       Before Class
       ========================= */
    @BeforeClass
    public void setUpClass() throws FileNotFoundException {
        utils = new utiles();
        utils.initializeBrowser();
        users = HelperClass.ReadvalidLoginUsers("validLoginUsers.json");
        System.out.println("Users loaded: " + users.length);
    }

    /* =========================
       Before Method
       ========================= */
    @BeforeMethod
    public void setUp() {
        System.out.println("Start TC02");
        homePage = new HomePage(utils);
        loginPage = new LoginPage(utils);
        signupPage = new SignupPage(utils);
    }

    /* =========================
       After Method
       ========================= */
    @AfterMethod
    public void tearDown() {
        System.out.println("End TC02");
    }

    /* =========================
       After Class
       ========================= */
    @AfterClass
    public void tearDownClass() throws Exception {
        System.out.println("Tear down Class");
        utils.closeBrowser();
    }
}
