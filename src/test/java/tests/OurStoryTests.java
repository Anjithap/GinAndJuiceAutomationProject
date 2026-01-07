package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.OurStoryPage;

public class OurStoryTests extends BaseTest {

    @Test
    public void verifyOurStoryPageContent() {
        OurStoryPage about = new OurStoryPage(driver);
        about.open();

        Assert.assertTrue(about.isTitleVisible());
        Assert.assertTrue(about.isContentVisible());
        //Assert.assertTrue(about.isAllTextBlocksVisible());
    }
}
