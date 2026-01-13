package org.example.pages;

import org.example.basePage.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;


public class LoginPage extends BasePage {
    // login data
    private final String email = "mahmoudharany20@gmail.com";
    private final String password = "X@eD@@H52-_?G_z";


    // locators
    @FindBy(id = "nav-link-accountList-nav-line-1")
    private WebElement loginBtn;

    @FindBy(id = "ap_email_login")
    private WebElement emailInput;

    @FindBy(css = "input.a-button-input")
    private WebElement continueBtn;

    @FindBy(css = "input#ap_password")
    private WebElement passwordInput;

    @FindBy(css = "input#ap_password")
    private WebElement signInBtn;


    public LoginPage(WebDriver driver) {
        super(driver);
    }


    public void validLogin() {
        click(loginBtn);
        type(emailInput, email);
        click(continueBtn);
        type(passwordInput,password);
        dismissAccept();
        click(signInBtn);

    }

    public void inValidLogin() {

    }

//    public boolean verifyLoginToAccountTitleIsVisible() {
//        return isVisible()
//                && .getText().equalsIgnoreCase(
//                "Login to your account");
//    }
//
//    public boolean verifyLoginErrorMessageIsVisible() {
//        return isVisible()
//                && .getText().equalsIgnoreCase(
//                "Your email or password is incorrect!");
//    }
}
