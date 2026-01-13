package org.example.pages;

import org.example.basePage.BasePage;
import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public class ProductListingPage extends BasePage {
    @FindBy(xpath = "//h1/b[text()='Video Games']")
    private WebElement videoGamesHeader;

    @FindBy(xpath = "//label[.//span[contains(text(),'Free Shipping')]]")
    private WebElement freeShippingCheckbox;

    @FindBy(css = "#p_n_condition-type\\/28071525031 > span > a > div > label > i")
    private WebElement newCheckbox;

    @FindBy(id = "s-result-sort-select")
    private WebElement sortDroplist;

    @FindBy(css = "[data-component-type='s-search-result']")
    private List<WebElement> productCards;

    @FindBy(css = ".s-pagination-next")
    private WebElement nextButton;

    public ProductListingPage(WebDriver driver) {
        super(driver);
    }

    public boolean verifyVideoGamesPageIsVisible() {
        return isVisible(videoGamesHeader);
    }

    public void addFilters() {
        click(freeShippingCheckbox);
        click(newCheckbox);
    }

    public void setSortDroplist() {
        selectDropdownByVisibleText(sortDroplist, "Price: High to Low");
    }

    public int addProductsBelowPrice(double maxPrice, int maxPages) {
        int totalAddedCount = 0;

        for (int i = 1; i <= maxPages; i++) {
            boolean addedOnThisPage = false;

            // 1. Always re-find cards to avoid StaleElementReferenceException after pagination
            for (WebElement card : productCards) {
                try {
                    // Find price LOCALLY within this specific card
                    WebElement priceElem = card.findElement(By.cssSelector(".a-price-whole"));
                    double price = Double.parseDouble(priceElem.getText().replace(
                            ",", ""));

                    if (price < maxPrice) {
                        // Find 'Add to cart' button LOCALLY within this specific card
                        List<WebElement> buttons = card.findElements(By.xpath(
                                ".//button[text()='Add to cart']"));

                        if (!buttons.isEmpty()) {
                            click(buttons.get(0));
                            totalAddedCount++;
                            addedOnThisPage = true;
                        }
                    }
                } catch (Exception e) {
                    // Skip cards that don't have a price or button
                }
            }

            // 2. Pagination Logic
            if (!addedOnThisPage && i < maxPages) {
                if (nextButton.isDisplayed() && nextButton.isEnabled()) {
                    click(nextButton);
                } else {
                    break;
                }
            } else if (addedOnThisPage) {
                // Requirement says: "add all products below 15k".
                // If you want to keep looking on other pages, remove this 'break'.
                break;
            }
        }
        return totalAddedCount;

    }

    // Step 7: Verification Method
    public boolean verifyCartCount(int expectedCount) {
        try {
            // Wait until the number inside the cart icon matches our expected count
            wait.until(ExpectedConditions.textToBe(By.xpath("//*[@id=\"nav-cart-count\"]"),
                    String.valueOf(expectedCount)));

            WebElement cartCountElement = driver.findElement(By.xpath("//*[@id=\"nav-cart-count\"]"));
            int actualCount = Integer.parseInt(cartCountElement.getText().trim());

            if (actualCount == expectedCount) {
                System.out.println("Verification Passed: " + "actual count is" + actualCount
                        + "& expected count is" + expectedCount);
                return true; // Return true so Assert.assertTrue passes
            }
        } catch (Exception e) {
            System.out.println("Verification Failed: Cart count did not update. Expected: " + expectedCount);
        }

        return false; // Return false if numbers don't match or timeout occurs
    }

}
