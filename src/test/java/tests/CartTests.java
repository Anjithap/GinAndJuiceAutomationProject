package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.ProductPage;
import pages.ProductDetailPage;
import pages.CartPage;

public class CartTests extends BaseTest {

    @Test
    public void verifyCartFeatures() {

        // Step 1: Open catalog
        ProductPage products = new ProductPage(driver);
        products.open();

        Assert.assertTrue(products.getProductCount() > 0, "No products found");

        // Step 2: Open first product
        products.viewProductDetails(0);

        ProductDetailPage detail = new ProductDetailPage(driver);

        // Step 3: Select quantity and add to cart
        detail.selectQuantity("2");
        detail.addToCart();

        // Step 4: Go to cart
        detail.clickViewCart();

        CartPage cart = new CartPage(driver);

        Assert.assertTrue(cart.isCartItemVisible(), "Cart item not visible");

        // Step 5: Change quantity
        cart.changeQuantity("3");

        // Step 6: Apply coupon
        cart.applyCoupon("TESTCOUPON");

        // Step 7: Remove item
        cart.removeItem();
    }
}
