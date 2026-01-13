package org.example.pages;

import org.example.basePage.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {
    @FindBy(id = "nav-link-accountList-nav-line-1")
    private WebElement welcomeMessage;

    @FindBy(css = "a#nav-hamburger-menu")
    private WebElement allMenuBtn;

    @FindBy(css = "a[aria-label='See All Categories']")
    private WebElement seeAll;

    @FindBy(css = "a[data-menu-id='16']")
    private WebElement videoGamesBtn;

    @FindBy(xpath = "//a[text()='All Video Games']")
    private WebElement allVideoGamesBtn;

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void openVideoGames(){
        click(allMenuBtn);
        click(seeAll);
        click(videoGamesBtn);
        click(allVideoGamesBtn);
    }

    public boolean verifyUserIsLogin() {
        return isVisible(welcomeMessage) &&
                welcomeMessage.getText().contains("Hello, mahmoud");
    }
}
