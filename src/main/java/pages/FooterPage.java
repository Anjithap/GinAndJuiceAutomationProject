package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

public class FooterPage {

    private WebDriverWait wait;

    public FooterPage(WebDriver driver) {
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    private By subscribeForm = By.id("subscribe");
    private By emailInput = By.cssSelector("#subscribe input[name='email']");
    private By subscribeButton = By.cssSelector("#subscribe button[type='submit']");

    private By footerProducts = By.cssSelector(".footer-lower .primary-links a[href='/catalog']");
    private By footerBlog = By.cssSelector(".footer-lower .primary-links a[href='/blog']");
    private By footerAbout = By.cssSelector(".footer-lower .primary-links a[href='/about']");

    public boolean isSubscribeVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(subscribeForm)).isDisplayed();
    }

    public void subscribe(String email) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(emailInput)).sendKeys(email);
        wait.until(ExpectedConditions.elementToBeClickable(subscribeButton)).click();
    }

    public boolean isFooterProductsVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(footerProducts)).isDisplayed();
    }

    public boolean isFooterBlogVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(footerBlog)).isDisplayed();
    }

    public boolean isFooterAboutVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(footerAbout)).isDisplayed();
    }
}
