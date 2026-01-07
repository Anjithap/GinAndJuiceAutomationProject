package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.FooterPage;
import pages.HomePage;

public class FooterTests extends BaseTest {

    @Test
    public void verifyFooterSubscriptionAndLinks() {
        HomePage home = new HomePage(driver);
        home.open();

        FooterPage footer = new FooterPage(driver);

        Assert.assertTrue(footer.isSubscribeVisible());
        footer.subscribe("test+" + System.currentTimeMillis() + "@example.com");

        Assert.assertTrue(footer.isFooterProductsVisible());
        Assert.assertTrue(footer.isFooterBlogVisible());
        Assert.assertTrue(footer.isFooterAboutVisible());
    }
}
