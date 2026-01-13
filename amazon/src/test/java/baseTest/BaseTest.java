package baseTest;

import org.example.pages.HomePage;
import org.example.pages.LoginPage;
import org.example.pages.ProductListingPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;

public class BaseTest {
    protected WebDriver driver;

    // Page Objects
    protected LoginPage loginPage;
    protected HomePage homePage;
    protected ProductListingPage productListingPage;


    @BeforeMethod
    public void setUp() {
        // Configure Chrome to auto-download files
        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://www.amazon.eg/");

        // Initialize page objects
        loginPage = new LoginPage(driver);
        homePage = new HomePage(driver);
        productListingPage =  new ProductListingPage(driver);

    }

    @AfterMethod
    public void tearDown() {
        try {
            if (driver != null) {
                driver.quit();
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }
}
