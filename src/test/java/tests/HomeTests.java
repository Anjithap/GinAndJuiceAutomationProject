package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.HomePage;

public class HomeTests extends BaseTest {

    @Test
    public void verifyHomePageLinksAndCartAndTitle() {
        HomePage home = new HomePage(driver);
        home.open();

        Assert.assertTrue(home.isProductsLinkVisible());
        Assert.assertTrue(home.isBlogLinkVisible());
        Assert.assertTrue(home.isOurStoryLinkVisible());
        Assert.assertTrue(home.isCartIconVisible());
        Assert.assertTrue(home.isProductsPreviewVisible());
        Assert.assertTrue(home.isBlogPreviewVisible());
        Assert.assertTrue(home.getPageTitle().contains("Home"));
    }
}
