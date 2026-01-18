package stepDef;

import io.cucumber.java.en.*;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.*;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;
import org.openqa.selenium.chrome.ChromeDriver;
import pageObject.medicareHomePage;
import pageObject.medicareCategoriesPage;
import pageObject.medicareProductsPage;
import hooks.Hooks;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

public class StepDefi {

    WebDriver driver;
    medicareHomePage homePage;
    medicareCategoriesPage categoriesPage;
    medicareProductsPage productPage;
    SoftAssert softAssert;

    @Before
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        softAssert = new SoftAssert();
        homePage = new medicareHomePage(driver);
        categoriesPage = new medicareCategoriesPage(driver);
        productPage = new medicareProductsPage(driver);
    }

    // Scenario 1
    @Given("The user opens Medicare home page")
    public void openHomePage() {
        homePage.openHomePage();
        Hooks.getTest().info("Opened Medicare home page");
    }

    @Then("Most viewed Medicines section should be visible")
    public void verifyMostViewedSection() {
        boolean visible = homePage.isMostViewedSectionVisible();
        softAssert.assertTrue(visible, "Most viewed section not visible!");
        if (visible) {
            Hooks.getTest().pass("Most viewed section is visible");
        } else {
            Hooks.getTest().fail("Most viewed section is not visible");
        }
        // ❌ Removed softAssert.assertAll() here
    }

    // Scenario 2
    @Given("user clicks on any Category")
    public void clickCategories() {
        categoriesPage.clickCategories();
        Hooks.getTest().info("Clicked on a category");
    }

    @Then("user should be navigated to the respective products page")
    public void verifyCategoryList() {
        boolean displayed = categoriesPage.isAntipyreticsBreadCrumbDisplayed();
        Assert.assertTrue(displayed, "Category list not displayed!"); // Hard assert
        if (displayed) {
            Hooks.getTest().pass("Category breadcrumb displayed correctly");
        } else {
            Hooks.getTest().fail("Category breadcrumb not displayed");
        }
    }

    // Scenario 3
    @Given("product is inserted into database")
    public void insertProductIntoDB() {
        productPage.insertProductIntoDB();
        Hooks.getTest().info("Product inserted into DB successfully");
    }

    @When("user opens product listing page")
    public void openProductListingPage() {
        productPage.openProductListingPage();
        Hooks.getTest().info("Opened product listing page");
    }

    @Then("inserted product should be visible")
    public void verifyInsertedProduct() {
        boolean present = productPage.isProductPresent("ParacetamolTest");
        Assert.assertTrue(present, "Inserted product not visible!"); // Hard assert
        if (present) {
            Hooks.getTest().pass("Inserted product is visible on product listing page");
        } else {
            Hooks.getTest().fail("Inserted product not visible on product listing page");
        }
    }

    @After
    public void tearDown(Scenario scenario) {
        // ✅ Collect all soft assertion failures at the end
        try {
            softAssert.assertAll();
        } catch (AssertionError ae) {
            Hooks.getTest().fail("Soft assertion failures: " + ae.getMessage());
            throw ae; // rethrow so Cucumber marks scenario failed
        }

        if (scenario.isFailed()) {
            String screenshotPath = captureScreenshot(scenario.getName());
            Hooks.getTest().fail("Scenario failed").addScreenCaptureFromPath(screenshotPath);

            final byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            scenario.attach(screenshot, "image/png", "screenshot");
        }

        if (driver != null) {
            driver.quit();
        }
    }

    // Helper method to capture screenshot and save to file
    public String captureScreenshot(String name) {
        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String path = System.getProperty("user.dir") + "/Screenshots/" + name + "_" + timestamp + ".png";

        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        try {
            org.apache.commons.io.FileUtils.copyFile(src, new File(path));
        } catch (Exception e) {
            System.out.println("Screenshot capture failed: " + e.getMessage());
        }
        return path;
    }
}
