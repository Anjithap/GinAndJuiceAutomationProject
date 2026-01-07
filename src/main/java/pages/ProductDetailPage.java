package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

public class ProductDetailPage {

    private WebDriverWait wait;

    public ProductDetailPage(WebDriver driver) {
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Locators
    private By productTitle = By.cssSelector("section.product h3");
    private By productPrice = By.cssSelector("section.product span.price");

    private By storeDropdown = By.cssSelector("#stockCheckForm select[name='storeId']");
    private By checkStockButton = By.cssSelector("#stockCheckForm button[type='submit']");
    private By stockResult = By.id("stockCheckResult");

    private By quantityDropdown = By.cssSelector("#addToCartForm select.product-quantity");
    private By addToCartButton = By.cssSelector("#addToCartForm button[type='submit']");

    private By viewCartButton = By.cssSelector(".view-cart-button a.button");

    public String getProductTitle() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(productTitle)).getText();
    }

    public String getProductPrice() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(productPrice)).getText();
    }

    public void selectStore(String storeName) {
        WebElement dropdown = wait.until(ExpectedConditions.visibilityOfElementLocated(storeDropdown));
        dropdown.click();
        dropdown.findElement(By.xpath("//option[normalize-space()='" + storeName + "']")).click();
    }

    public void checkStock() {
        wait.until(ExpectedConditions.elementToBeClickable(checkStockButton)).click();
    }

    public String getStockResult() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(stockResult)).getText();
    }

    public void selectQuantity(String qty) {
        WebElement dropdown = wait.until(ExpectedConditions.visibilityOfElementLocated(quantityDropdown));
        dropdown.click();
        dropdown.findElement(By.xpath("//option[@value='" + qty + "']")).click();
    }

    public void addToCart() {
        wait.until(ExpectedConditions.elementToBeClickable(addToCartButton)).click();
    }

    public void clickViewCart() {
        wait.until(ExpectedConditions.elementToBeClickable(viewCartButton)).click();
    }
}
