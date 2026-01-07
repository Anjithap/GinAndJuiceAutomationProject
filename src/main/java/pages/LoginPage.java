package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    private WebDriver driver;

    private By emailInput = By.id("CustomerEmail");
    private By passwordInput = By.id("CustomerPassword");
    private By loginButton = By.cssSelector("button[type='submit'], input[type='submit']");
    private By errorMessage = By.cssSelector(".errors, .form-message--error");
    private By myAccountLink = By.cssSelector("a[href*='account'], .account-link");
    private By logoutLink = By.cssSelector("a[href*='logout'], .logout");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void openLoginPage(String baseUrl) {
        driver.get(baseUrl + "/account/login");
    }

    public void login(String username, String password) {
        driver.findElement(emailInput).clear();
        driver.findElement(emailInput).sendKeys(username);
        driver.findElement(passwordInput).clear();
        driver.findElement(passwordInput).sendKeys(password);
        driver.findElement(loginButton).click();
    }

    public boolean isLoginErrorDisplayed() {
        return driver.findElements(errorMessage).size() > 0;
    }

    public boolean isMyAccountVisible() {
        return driver.findElements(myAccountLink).size() > 0;
    }

    public void logout() {
        driver.findElement(logoutLink).click();
    }

    public boolean isLoginButtonVisible() {
        return driver.findElement(loginButton).isDisplayed();
    }
}
