package testPackage;

import org.testng.Assert.*;
import java.io.FileNotFoundException;

import org.testng.annotations.*;
import utiles.utiles;
import pages.*;

import static org.testng.Assert.*;

/**
 * Test Case: Register User
 *
 * Test Steps:
 * 1. Launch browser
 * 2. Navigate to url 'http://automationexercise.com'
 * 3. Verify that home page is visible successfully
 * 4. Click on 'Signup / Login' button
 * 5. Verify 'New User Signup!' is visible
 * 6. Enter name and email address
 * 7. Click 'Signup' button
 * 8. Verify that 'ENTER ACCOUNT INFORMATION' is visible
 * 9. Fill details: Title, Name, Email, Password, Date of birth
 * 10. Select checkbox 'Sign up for our newsletter!'
 * 11. Select checkbox 'Receive special offers from our partners!'
 * 12. Fill details: First name, Last name, Company, Address, Address2,
 *     Country, State, City, Zipcode, Mobile Number
 * 13. Click 'Create Account' button
 * 14. Verify that 'ACCOUNT CREATED!' is visible
 * 15. Click 'Continue' button
 * 16. Verify that 'Logged in as username' is visible
 * 17. Click 'Delete Account' button
 * 18. Verify that 'ACCOUNT DELETED!' is visible and click 'Continue' button
 */

@Test(groups = {"signup", "smoke", "regression"})
public class TC01_RegisterUser  {

    /* =========================
       Variables & Page Objects
       ========================= */

    private utiles utils;
    private HomePage homePage;
    private LoginPage loginPage;
    private SignupPage signupPage;

    static CreateAccountUsers[] users;

    /* =========================
       Data Provider
       ========================= */

    @DataProvider(name = "usersData")
    public CreateAccountUsers[] data() {
        return users;
    }

    /* =========================
       Test Case
       ========================= */

    @Test(dataProvider = "usersData")
    public void RegisterUser(CreateAccountUsers users) {

        // Navigate to application
        utils.navigateToURL("https://automationexercise.com/");


        // Verify home page is visible
        assertTrue(
                homePage.HomePageHeader().contains("Automation"),
                "the home page is invisible"
        );
        System.out.println("HomePage Header is visible " + homePage.HomePageHeader());

        // Navigate to Signup / Login page
        homePage.clickSignupLogin();

        // Verify Signup header
        assertTrue(
                loginPage.SignupHeader().contains("New User Signup!"),
                "the signup header is invisible"
        );
        System.out.println("'New User Signup!' is visible");

        // Signup with new user
        loginPage.signup(users.SignUpName, users.SignUpEmail);

        // Verify Enter Account Information page
        assertTrue(
                signupPage.getEnterInfoHeader().contains("ENTER ACCOUNT INFORMATION"),
                "Enter Account Information is invisible"
        );
        System.out.println("'Enter Account Information' is visible");

        // Fill signup form
        signupPage.fillSignupForm(
                users.gender,
                users.password,
                users.day,
                users.month,
                users.year,
                users.firstName,
                users.lastName,
                users.company,
                users.address1,
                users.address2,
                users.country,
                users.state,
                users.city,
                users.zipcode,
                users.mobileNumber
        );
        System.out.println("Account info filled");

        // Verify account created
        assertTrue(
                signupPage.createdAccountHeader().contains("ACCOUNT CREATED!"),
                "ACCOUNT CREATED is invisible"
        );
        System.out.println("'ACCOUNT CREATED' is visible");

        // Continue after account creation
        signupPage.clickContinueButton();

        // Verify logged in user name
        assertTrue(homePage.getLogInText().contains(users.SignUpName));

        // Delete account
        homePage.DeleteAccount();
        homePage.clickDeleteAccount();
        System.out.println("Account Deleted Successfully");

        // Verify account deleted
        assertTrue(
                homePage.getAccountDeletedText().contains("ACCOUNT DELETED!"),
                "Account Deleted is invisible"
        );
        System.out.println("'Account Deleted Successfully' is visible");

        // Continue after deletion
        signupPage.clickContinueButton();
    }

    /* =========================
       Before Class
       ========================= */

    @BeforeClass
    public void setUpClass() throws FileNotFoundException {

        utils = new utiles();
        utils.initializeBrowser();

        // Load test data
        users = HelperClass.ReadCreateAccountUsers("testData.json");
        System.out.println("Users loaded: " + users.length);
    }

    /* =========================
       Before Method
       ========================= */

    @BeforeMethod
    public void setUp()  {

        System.out.println("Start TC01_RegisterUser");

        homePage = new HomePage(utils);
        loginPage = new LoginPage(utils);
        signupPage = new SignupPage(utils);
    }

    /* =========================
       After Method
       ========================= */

    @AfterMethod
    public void tearDown()  {
        System.out.println("End TC01_RegisterUser");
    }

    /* =========================
       After Class
       ========================= */

    @AfterClass
    public void tearDownClass()  {

        System.out.println("Tear down Class");
        utils.closeBrowser();
    }
}
