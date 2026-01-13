package testPackage;

import org.testng.annotations.*;
import pages.*;
import utiles.utiles;

import java.io.FileNotFoundException;

import static org.testng.Assert.*;

/**
 * Test Case: Logout
 *
 * Test Steps:
 * 1. Launch browser
 * 2. Navigate to url 'http://automationexercise.com'
 * 3. Verify that home page is visible successfully
 * 4. Click on 'Signup / Login' button
 * 5. Verify 'Login to your account' is visible
 * 6. Enter correct email address and password
 * 7. Click 'login' button
 * 8. Verify that 'Logged in as username' is visible
 * 9. Click 'Logout' button
 * 10. Verify that user is navigated to login page
 */
@Test(groups = {"login"})
public class TC04_Logout {

    /* =========================
       Variables & Page Objects
       ========================= */
    private HomePage homePage;
    private LoginPage loginPage;
    private SignupPage signupPage;
    private utiles utils;

    static LogoutUser[] users;

    /* =========================
       Data Provider
       ========================= */
    @DataProvider(name = "logoutData")
    public LogoutUser[] Data() {
        return users;
    }

    /* =========================
       Test Case
       ========================= */
    @Test(dataProvider = "logoutData")
    public void Logout(LogoutUser users) {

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

        // Logout
        homePage.clickLogout();

        // Verify login page is visible again
        assertTrue(loginPage.LoginHeader().contains("Login to your account"), "login header not found");
        System.out.println("login page is visible " + loginPage.LoginHeader());
    }

    /* =========================
       Before Class
       ========================= */
    @BeforeClass
    public void SetupClass() throws FileNotFoundException {
        utils = new utiles();
        utils.initializeBrowser();

        // Load test data
        users = HelperClass.ReadLogoutUser("LogoutData.json");
        System.out.println("users loaded: " + users.length);
    }

    /* =========================
       Before Method
       ========================= */
    @BeforeMethod
    public void SetupMethod() throws FileNotFoundException {
        System.out.println("setup Method TC04");

        homePage = new HomePage(utils);
        loginPage = new LoginPage(utils);
        signupPage = new SignupPage(utils);
    }

    /* =========================
       After Method
       ========================= */
    @AfterMethod
    public void TearDownMethod() throws FileNotFoundException {
        System.out.println("tear down Method TC04");
    }

    /* =========================
       After Class
       ========================= */
    @AfterClass
    public void TearDownClass() throws FileNotFoundException {
        utils.closeBrowser();
        System.out.println("close TC04");
    }
}
