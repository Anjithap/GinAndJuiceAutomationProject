package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;
import java.util.List;

public class ProductPage {

    private WebDriver driver;
    private WebDriverWait wait;

    public ProductPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    private By pageContainer = By.cssSelector("div.container.is-page");
    private By searchBar = By.id("searchBar");
    private By searchButton = By.cssSelector("section.search button.button");

    private By categoryFilters = By.cssSelector("#react-container .filter-category");
    private By productTiles = By.cssSelector("section.container-list-tiles > a");

    public void open() {
        driver.get("https://ginandjuice.shop/catalog");
        wait.until(ExpectedConditions.visibilityOfElementLocated(pageContainer));
    }

    public void search(String term) {
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(searchBar));
        input.clear();
        input.sendKeys(term);
        wait.until(ExpectedConditions.elementToBeClickable(searchButton)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(pageContainer));
    }

    public void selectCategory(String category) {
        List<WebElement> filters = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(categoryFilters));
        for (WebElement f : filters) {
            if (f.getText().trim().equalsIgnoreCase(category)) {
                f.click();
                wait.until(ExpectedConditions.visibilityOfElementLocated(pageContainer));
                return;
            }
        }
        throw new RuntimeException("Category not found: " + category);
    }

    public int getProductCount() {
        return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(productTiles)).size();
    }

    public void viewProductDetails(int index) {
        List<WebElement> tiles = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(productTiles));
        if (tiles.isEmpty()) throw new RuntimeException("No products found");
        if (index >= tiles.size()) throw new RuntimeException("Index out of range");
        tiles.get(index).click();
    }
}
