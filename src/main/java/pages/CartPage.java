package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

public class CartPage {

    private WebDriverWait wait;

    public CartPage(WebDriver driver) {
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Locators
    private By cartItem = By.cssSelector(".cart-item");
    private By itemTitle = By.cssSelector(".cart-item .item-title a");
    private By itemPrice = By.cssSelector(".cart-item .item-price");

    private By quantityDropdown = By.cssSelector(".cart-item select.product-quantity");
    private By removeButton = By.cssSelector(".cart-item .remove-icon button");

    private By totalPrice = By.cssSelector(".cart-order-section strong");

    private By couponInput = By.cssSelector("#coupon-form input[name='coupon']");
    private By applyCouponButton = By.cssSelector("#coupon-form button[type='submit']");

    private By placeOrderButton = By.cssSelector("form[action='/catalog/cart/checkout'] button[type='submit']");

    public boolean isCartItemVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(cartItem)).isDisplayed();
    }

    public String getItemTitle() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(itemTitle)).getText();
    }

    public String getItemPrice() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(itemPrice)).getText();
    }

    public void changeQuantity(String qty) {
        WebElement dropdown = wait.until(ExpectedConditions.visibilityOfElementLocated(quantityDropdown));
        dropdown.click();
        dropdown.findElement(By.xpath("//option[@value='" + qty + "']")).click();
    }

    public void removeItem() {
        wait.until(ExpectedConditions.elementToBeClickable(removeButton)).click();
    }

    public String getTotalPrice() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(totalPrice)).getText();
    }

    public void applyCoupon(String coupon) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(couponInput)).sendKeys(coupon);
        wait.until(ExpectedConditions.elementToBeClickable(applyCouponButton)).click();
    }

    public void placeOrder() {
        wait.until(ExpectedConditions.elementToBeClickable(placeOrderButton)).click();
    }
}
