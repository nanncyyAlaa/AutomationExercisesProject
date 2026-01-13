package testPackage;

import org.testng.annotations.*;
import pages.*;
import utiles.utiles;
import java.io.FileNotFoundException;
import java.io.IOException;
import static org.testng.Assert.*;

/**
 * Test Case: View Products by Category
 *
 * Test Steps:
 * 1. Launch browser
 * 2. Navigate to url 'https://automationexercise.com/'
 * 3. Verify that home page is visible
 * 4. Verify 'CATEGORY' header is visible
 * 5. Click on 'Women' category
 * 6. Click on 'Dress' sub-category
 * 7. Verify 'WOMEN - DRESS PRODUCTS' header is visible
 * 8. Click on 'Men' category
 * 9. Click on 'Tshirts' sub-category
 * 10. Verify 'MEN - TSHIRTS PRODUCTS' header is visible
 */

@Test(groups = {"product"})
public class TC18_ViewCategoryProducts{
    private utiles utils;
    private HomePage homePage;

    @Test
    public void testViewCategoryProducts(){
        // Navigate to Home
        utils.navigateToURL("https://automationexercise.com/");

        assertTrue(homePage.HomePageHeader().contains("Automation"), "Home page is invisible");
        System.out.println("HomePage Header is visible: " + homePage.HomePageHeader());

        // Verify Category section
        assertTrue(homePage.getCategoryHeader().contains("CATEGORY"), "Category section is invisible");
        System.out.println("Category Header is visible: " + homePage.getCategoryHeader());

        // Women -> Dress
        homePage.clickWomenCategory();
        homePage.clickDressCategory();
        assertTrue(homePage.getDressCategoryHeader().contains("WOMEN - DRESS PRODUCTS"), "Dress category page is invisible");
        System.out.println("Dress Header is visible: " + homePage.getDressCategoryHeader());

        // Men -> Tshirts
        homePage.clickMenCategory();
        homePage.clickTshirtsCategory();
        assertTrue(homePage.getTshirtsHeader().contains("MEN - TSHIRTS PRODUCTS"), "Tshirt category page is invisible");
        System.out.println("Tshirt Header is visible: " + homePage.getTshirtsHeader());
    }

    @BeforeClass
    public void setUp(){
        utils = new utiles();
        utils.initializeBrowser();
        System.out.println("Browser initialized TC18");
    }

    @AfterClass
    public void tearDown() {
        utils.closeBrowser();
        System.out.println("Browser closed TC18");
    }

    @BeforeMethod
    public void setUpBeforeMethod() throws Exception {
        homePage = new HomePage(utils);
        System.out.println("Setup TC18");
    }

    @AfterMethod
    public void tearDownAfterMethod() throws Exception {
        System.out.println("Tear down TC18");
    }
}
