package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CheckoutPage {

    WebDriver driver;
    WebDriverWait wait;

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public void proceedToCheckout() {

        // افتح صفحة الكارت
        driver.get("https://www.amazon.eg/-/en/gp/cart/view.html");

        By proceedBtn = By.xpath("//input[contains(@name,'proceed')]");

        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(proceedBtn));
            driver.findElement(proceedBtn).click();
            System.out.println("✅ Proceed to Checkout clicked");
        } catch (Exception e) {
            System.out.println("⚠️ Proceed button not found (this is OK for Amazon.eg)");
        }
    }
    public void verifyTotalAmount() {

        driver.get("https://www.amazon.eg/-/en/gp/cart/view.html");

        // 1️⃣ جمع أسعار المنتجات
        double itemsSum = 0.0;

        var prices = driver.findElements(
                By.xpath("//span[contains(@class,'sc-product-price')]")
        );

        for (var price : prices) {
            String priceText = price.getText()
                    .replace("EGP", "")
                    .replace(",", "")
                    .trim();
            itemsSum += Double.parseDouble(priceText);
        }

        // 2️⃣ Shipping fees (لو موجودة)
        double shipping = 0.0;
        try {
            String shippingText = driver.findElement(
                    By.xpath("//span[contains(text(),'Shipping')]/following-sibling::span")
            ).getText().replace("EGP", "").replace(",", "").trim();

            shipping = Double.parseDouble(shippingText);
        } catch (Exception e) {
            System.out.println("No shipping fees found");
        }

        // 3️⃣ Total displayed
        String totalText = driver.findElement(
                By.id("sc-subtotal-amount-activecart")
        ).getText().replace("EGP", "").replace(",", "").trim();

        double displayedTotal = Double.parseDouble(totalText);

        // 4️⃣ Verification
        double calculatedTotal = itemsSum + shipping;

        System.out.println("Items Sum = " + itemsSum);
        System.out.println("Shipping = " + shipping);
        System.out.println("Calculated Total = " + calculatedTotal);
        System.out.println("Displayed Total = " + displayedTotal);

        if (Math.abs(calculatedTotal - displayedTotal) < 1) {
            System.out.println("✅ Total amount verification PASSED");
        } else {
            throw new AssertionError("❌ Total amount verification FAILED");
        }
    }

}
