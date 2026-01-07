package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;
import java.util.List;

public class BlogPage {

    private WebDriver driver;
    private WebDriverWait wait;

    public BlogPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    private By pageContainer = By.cssSelector("div.container.is-page");
    private By searchInput = By.cssSelector("section.search input[name='search']");
    private By searchButton = By.cssSelector("section.search button.button");
    private By blogPosts = By.cssSelector("section.blog-list .blog-post");
    private By viewPostButton = By.cssSelector("a.button.is-small");

    public void open() {
        driver.get("https://ginandjuice.shop/blog");
        wait.until(ExpectedConditions.visibilityOfElementLocated(pageContainer));
    }

    public void search(String term) {
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(searchInput));
        input.clear();
        input.sendKeys(term);
        wait.until(ExpectedConditions.elementToBeClickable(searchButton)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(pageContainer));
    }

    public int getPostCount() {
        return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(blogPosts)).size();
    }

    public void openFirstPost() {
        List<WebElement> posts = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(blogPosts));
        posts.get(0).findElement(viewPostButton).click();
    }
}
