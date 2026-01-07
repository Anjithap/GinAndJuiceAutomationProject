package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

public class HomePage {

    private WebDriver driver;
    private WebDriverWait wait;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Header links
    private By productsLink = By.cssSelector("ul.primary-links a.button[href='/catalog']");
    private By blogLink = By.cssSelector("ul.primary-links a.button[href='/blog']");
    private By ourStoryLink = By.cssSelector("ul.primary-links a.button[href='/about']");
    private By cartIcon = By.cssSelector("a.cart-icon");

    // Preview sections
    private By productsPreviewTiles = By.cssSelector("#productsPreview .container-list-tiles a");
    private By blogPreviewPosts = By.cssSelector("#blogPreview .blog-post");

    public void open() {
        driver.get("https://ginandjuice.shop/");
    }

    public boolean isProductsLinkVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(productsLink)).isDisplayed();
    }

    public boolean isBlogLinkVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(blogLink)).isDisplayed();
    }

    public boolean isOurStoryLinkVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(ourStoryLink)).isDisplayed();
    }

    public boolean isCartIconVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(cartIcon)).isDisplayed();
    }

    public boolean isProductsPreviewVisible() {
        return !wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(productsPreviewTiles)).isEmpty();
    }

    public boolean isBlogPreviewVisible() {
        return !wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(blogPreviewPosts)).isEmpty();
    }

    public String getPageTitle() {
        return driver.getTitle();
    }
}
