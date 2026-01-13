package testCases;

import baseTest.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CheckoutPage;

public class TestCases extends BaseTest {
    @Test(priority = 1)
    public void e2E() {
        //loginPage.validLogin();
        //homePage.verifyUserIsLogin();
        homePage.openVideoGames();
        Assert.assertTrue(productListingPage.verifyVideoGamesPageIsVisible());
        productListingPage.addFilters();
        productListingPage.setSortDroplist();
        int expectedCount = productListingPage.addProductsBelowPrice(15000,5);
        Assert.assertTrue(productListingPage.verifyCartCount(expectedCount));
        //step8
        CheckoutPage checkoutPage = new CheckoutPage(driver);
        checkoutPage.proceedToCheckout();
//step9

        checkoutPage.verifyTotalAmount();

    }
}
