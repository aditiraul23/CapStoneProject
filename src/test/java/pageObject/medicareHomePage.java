package pageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class medicareHomePage {
    WebDriver driver;

    // Locators
    private By mostViewedSection = By.xpath("//h3[text()='Most Viewed Medicines']");

    public medicareHomePage(WebDriver driver) {
        this.driver = driver;
    }

    // Methods
    public void openHomePage() {
        driver.get("http://localhost:8081/medicare/home"); // replace URL
    }

    public boolean isMostViewedSectionVisible() {
        return driver.findElement(mostViewedSection).isDisplayed();
    }
}


