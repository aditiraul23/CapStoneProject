package pageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class medicareCategoriesPage {
    WebDriver driver;

    // Locators
    private By categoriesBtn = By.id("a_Antipyretics"); // replace locator
    private By antipyreticsBreadcrumb = By.id("//ol[@class='breadcrumb']//li[text()='Antipyretics']");   // replace locator

    public medicareCategoriesPage(WebDriver driver) {
        this.driver = driver;
    }

    // Methods
    public void clickCategories() {
        driver.findElement(categoriesBtn).click();
    }

    public boolean isAntipyreticsBreadCrumbDisplayed() {
        return driver.findElement(antipyreticsBreadcrumb).isDisplayed();
    }
}
