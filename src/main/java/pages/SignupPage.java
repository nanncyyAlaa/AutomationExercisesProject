package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utiles.utiles;

/**
 * SignupPage
 * -----------
 * This class handles:
 * - User signup form
 * - Personal information entry
 * - Address information entry
 * - Account creation flow
 */
public class SignupPage {

    /* =========================
       Variables & Constructor
       ========================= */

    WebDriver driver;
    utiles utiles;

    public SignupPage(utiles utiles) {
        this.utiles = utiles;
    }

    /* =========================
       Personal Information Locators
       ========================= */

    private final By EnterInfoHeader =
            By.cssSelector("#form h2 b");

    private final By TitleMr =
            By.id("id_gender1");

    private final By TitleMrs =
            By.id("id_gender2");

    private final By Name =
            By.id("name");

    private final By Email =
            By.id("email");

    private final By Password =
            By.id("password");

    private final By DayDropdown =
            By.id("days");

    private final By MonthDropdown =
            By.id("months");

    private final By YearDropdown =
            By.id("years");

    private final By NewSletterCheckbox =
            By.id("newsletter");

    private final By SpecialoffersCheckbox =
            By.id("optin");

    /* =========================
       Address Information Locators
       ========================= */

    private final By AddressHeader =
            By.xpath("/html/body/section/div/div/div/div[1]/form/h2/b");

    private final By FirstName =
            By.id("first_name");

    private final By LastName =
            By.id("last_name");

    private final By Company =
            By.id("company");

    private final By Address =
            By.id("address1");

    private final By Address2 =
            By.id("address2");

    private final By Country =
            By.id("country");

    private final By State =
            By.id("state");

    private final By City =
            By.id("city");

    private final By Zipcode =
            By.id("zipcode");

    private final By MobileNumber =
            By.id("mobile_number");

    /* =========================
       Account Actions Locators
       ========================= */

    private final By CreateAccountButton =
            By.cssSelector("button[data-qa = 'create-account']");

    private final By CreatedAccount =
            By.xpath("//*[@id='form']/div/div/div/h2/b");

    private final By ContinueButton =
            By.xpath("//*[@id='form']/div/div/div/div/a");

    /* =========================
       Personal Information Actions
       ========================= */

    public void SelectTitle(String title) {
        if (title.equalsIgnoreCase("mr.")) {
            utiles.selectRadioButton(TitleMr);
        } else if (title.equalsIgnoreCase("mrs.")) {
            utiles.selectRadioButton(TitleMrs);
        }
    }

    public void EnterSignupName(String name) {
        utiles.sendKeys(Name, name);
    }

    public void EnterSignupEmail(String email) {
        utiles.sendKeys(Email, email);
    }

    public void EnterSignupPassword(String password) {
        utiles.sendKeys(Password, password);
    }

    public void EnterDOB(String day, String month, String year) {
        utiles.selectDropdownByValue(DayDropdown, day);
        utiles.selectDropdownByValue(MonthDropdown, month);
        utiles.selectDropdownByValue(YearDropdown, year);
    }

    public void setNewSletterCheckbox() {
        utiles.checkCheckbox(NewSletterCheckbox);
    }

    public void setSpecialoffersCheckbox() {
        utiles.checkCheckbox(SpecialoffersCheckbox);
    }

    /* =========================
       Address Information Actions
       ========================= */

    public void setFirstName(String firstName) {
        utiles.sendKeys(FirstName, firstName);
    }

    public void setLastName(String lastName) {
        utiles.sendKeys(LastName, lastName);
    }

    public void setCompany(String company) {
        utiles.sendKeys(Company, company);
    }

    public void setAddress(String address) {
        utiles.sendKeys(Address, address);
    }

    public void setAddress2(String address2) {
        utiles.sendKeys(Address2, address2);
    }

    public void setCountry(String country) {
        utiles.selectDropdownByValue(Country, country);
    }

    public void setState(String state) {
        utiles.sendKeys(State, state);
    }

    public void setCity(String city) {
        utiles.sendKeys(City, city);
    }

    public void setZipcode(String zipcode) {
        utiles.sendKeys(Zipcode, zipcode);
    }

    public void setMobileNumber(String mobileNumber) {
        utiles.sendKeys(MobileNumber, mobileNumber);
    }

    /* =========================
       Account Creation Actions
       ========================= */

    public void setCreateAccountButton() {
        utiles.click(CreateAccountButton);
    }

    public void clickContinueButton() {
        utiles.click(ContinueButton);
    }

    /* =========================
       Validations & Getters
       ========================= */

    public String createdAccountHeader() {
        return utiles.getText(CreatedAccount);
    }

    public String getEnterInfoHeader() {
        return utiles.getText(EnterInfoHeader);
    }

    /* =========================
       Business Flow
       ========================= */

    public void fillSignupForm(
            String title,
            String password,
            String day,
            String month,
            String year,
            String firstName,
            String lastName,
            String company,
            String address1,
            String address2,
            String country,
            String state,
            String city,
            String zipcode,
            String mobileNumber) {

        SelectTitle(title);
        EnterSignupPassword(password);
        EnterDOB(day, month, year);
        setNewSletterCheckbox();
        setSpecialoffersCheckbox();
        setFirstName(firstName);
        setLastName(lastName);
        setCompany(company);
        setAddress(address1);
        setAddress2(address2);
        setCountry(country);
        setState(state);
        setCity(city);
        setZipcode(zipcode);
        setMobileNumber(mobileNumber);
        setCreateAccountButton();
    }

    /* =========================
       Utils Setter
       ========================= */

    public void setUtiles(utiles utiles) {
        this.utiles = utiles;
    }
}
