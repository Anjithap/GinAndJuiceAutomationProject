package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.BlogPage;

public class BlogTests extends BaseTest {

    @Test
    public void verifyBlogSearchAndViewPost() {
        BlogPage blog = new BlogPage(driver);
        blog.open();

        Assert.assertTrue(blog.getPostCount() > 0);

        blog.search("Day");
        Assert.assertTrue(blog.getPostCount() > 0);

        blog.openFirstPost();
        Assert.assertTrue(driver.getCurrentUrl().contains("/blog/post"));
    }
}
