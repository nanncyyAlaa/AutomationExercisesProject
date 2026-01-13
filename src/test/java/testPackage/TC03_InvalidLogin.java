package testPackage;

import org.testng.annotations.*;
import pages.*;
import utiles.utiles;
import static org.testng.Assert.*;

/**
 * Test Case: Invalid Login
 *
 * Test Steps:
 * 1. Launch browser
 * 2. Navigate to url 'http://automationexercise.com'
 * 3. Verify that home page is visible successfully
 * 4. Click on 'Signup / Login' button
 * 5. Verify 'Login to your account' is visible
 * 6. Enter incorrect email address and password
 * 7. Click 'login' button
 * 8. Verify error 'Your email or password is incorrect!' is visible
 */
@Test(groups = {"login", "negative"})
public class TC03_InvalidLogin {

    /* =========================
       Variables & Page Objects
       ========================= */
    private HomePage homePage;
    private LoginPage loginPage;
    private SignupPage signupPage;
    private utiles utils;

    static invalidLoginUsers[] users;

    /* =========================
       Data Provider
       ========================= */
    @DataProvider(name = "invalidUsers")
    public static invalidLoginUsers[] getUsers() {
        return users;
    }

    /* =========================
       Test Case
       ========================= */
    @Test(dataProvider = "invalidUsers")
    public void invalidLogin(invalidLoginUsers users) {

        // Navigate to application
        utils.navigateToURL("http://automationexercise.com");


        // Verify home page header
        assertTrue(homePage.HomePageHeader().contains("Automation"), "home page not found");
        System.out.println("home page found");

        // Click Signup/Login
        homePage.clickSignupLogin();

        // Verify Login page header
        assertTrue(loginPage.LoginHeader().contains("Login to your account"), "login header not found");
        System.out.println("login header found");

        // Perform login with invalid credentials
        loginPage.login(users.SignInEmail, users.SignInPassword);
        System.out.println("login attempted");

        // Verify error message
        assertTrue(loginPage.ErrorLoginMsg().contains("Your email or password is incorrect!"),
                "login error msg not displayed");
        System.out.println("login failed as expected");
    }

    /* =========================
       Before Class
       ========================= */
    @BeforeClass
    public void setUpClass() throws Exception {
        utils = new utiles();
        utils.initializeBrowser();

        // Load test data
        users = HelperClass.ReadinvalidLoginUsers("InvalidLoginData.json");
        System.out.println("users loaded: " + users.length);
    }

    /* =========================
       Before Method
       ========================= */
    @BeforeMethod
    public void setUpMethod() throws Exception {
        System.out.println("Before method TC03");

        homePage = new HomePage(utils);
        loginPage = new LoginPage(utils);
        signupPage = new SignupPage(utils);
    }

    /* =========================
       After Method
       ========================= */
    @AfterMethod
    public void tearDownMethod() throws Exception {
        System.out.println("Method tearDown TC03");
    }

    /* =========================
       After Class
       ========================= */
    @AfterClass
    public void tearDownClass() throws Exception {
        System.out.println("Tear down class");
        utils.closeBrowser();
    }
}
