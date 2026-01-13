package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utiles.utiles;

/**
 * LoginPage
 * ----------
 * This class handles:
 * - User Login
 * - User Signup
 * - Login & Signup validations
 */
public class LoginPage {

    /* =========================
       Variables & Constructor
       ========================= */

    WebDriver driver;
    utiles utiles;

    public LoginPage(utiles utiles) {
        this.utiles = utiles;
    }

    /* =========================
       Login Page Locators
       ========================= */

    private final By LoginHeader =
            By.xpath("//h2[contains(text(),'Login')]");

    private final By LoginMail =
            By.cssSelector("input[data-qa='login-email']");

    private final By LoginPassword =
            By.cssSelector("input[data-qa ='login-password']");

    private final By LoginButton =
            By.xpath("//button[@data-qa = 'login-button' ]");

    private final By errorMsg =
            By.xpath("//p[contains(text(),'Your email or password ')]");

    /* =========================
       Signup Page Locators
       ========================= */

    private final By SignupHeader =
            By.xpath("//h2[contains(text(),'New User Signup!')]");

    private final By SignupName =
            By.cssSelector("input[data-qa = 'signup-name']");

    private final By SignupEmail =
            By.cssSelector("input[data-qa = 'signup-email']");

    private final By SignupButton =
            By.cssSelector("button[data-qa = 'signup-button']");

    private final By AlreadyExistedAcc =
            By.xpath("//p[contains(text(),'Email Address already exist!')]");

    /* =========================
       Login Actions
       ========================= */

    public void EnterLoginMail(String email) {
        utiles.sendKeys(LoginMail, email);
    }

    public void EnterLoginPassword(String password) {
        utiles.sendKeys(LoginPassword, password);
    }

    public void clickLoginButton() {
        utiles.click(LoginButton);
    }

    /* =========================
       Signup Actions
       ========================= */

    public void EnterSignupName(String name) {
        utiles.sendKeys(SignupName, name);
    }

    public void EnterSignupEmail(String Signup_Email) {
        utiles.sendKeys(SignupEmail, Signup_Email);
    }

    public void clickSignupButton() {
        utiles.click(SignupButton);
    }

    /* =========================
       Business Flows
       ========================= */

    // Complete login flow
    public void login(String email, String password) {
        EnterLoginMail(email);
        EnterLoginPassword(password);
        clickLoginButton();
    }

    // Complete signup flow
    public void signup(String name, String Signup_Email) {
        System.out.println("Starting signup process in LoginPage");
        EnterSignupName(name);
        System.out.println("Name entered successfully");
        EnterSignupEmail(Signup_Email);
        System.out.println("Email entered successfully");
        clickSignupButton();
        System.out.println("Signup button clicked");
    }

    /* =========================
       Getters & Validations
       ========================= */

    public String SignupHeader() {
        return utiles.getText(SignupHeader);
    }

    public String LoginHeader() {
        return utiles.getText(LoginHeader);
    }

    public String ErrorLoginMsg() {
        return utiles.getText(errorMsg);
    }

    public String ErrorSignupMsg() {
        return utiles.getText(AlreadyExistedAcc);
    }

    /* =========================
       Utils Setter
       ========================= */

    public void setUtiles(utiles utiles) {
        this.utiles = utiles;
    }
}
