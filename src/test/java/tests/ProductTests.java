package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.ProductPage;

public class ProductTests extends BaseTest {

    @Test
    public void verifyProductFlowAndCategories() {
        ProductPage page = new ProductPage(driver);
        page.open();

        Assert.assertTrue(page.getProductCount() > 0);

        page.selectCategory("Gin");
        Assert.assertTrue(page.getProductCount() > 0);

        page.search("Cocktail");
        Assert.assertTrue(page.getProductCount() > 0);

        page.viewProductDetails(0);
    }
}
