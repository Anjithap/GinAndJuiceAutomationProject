package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

public class OurStoryPage {

    private WebDriver driver;
    private WebDriverWait wait;

    public OurStoryPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    private By title = By.xpath("//h1[normalize-space()='OUR STORY']");
    private By content = By.id("aboutContent");

    public void open() {
        driver.get("https://ginandjuice.shop/about");
        wait.until(ExpectedConditions.visibilityOfElementLocated(title));
    }

    public boolean isTitleVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(title)).isDisplayed();
    }

    public boolean isContentVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(content)).isDisplayed();
    }
}
