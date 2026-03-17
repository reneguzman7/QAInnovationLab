package com.nttdata.page;

import org.openqa.selenium.By;

public class LoginPage {

    public static By signInLink = By.cssSelector("a[title='Log in to your customer account']");
    public static By userInput = By.cssSelector("input[name='email']");
    public static By passInput = By.cssSelector("input[name='password']");
    public static By loginButton = By.id("submit-login");
    public static By accountName = By.cssSelector("a.account span.hidden-sm-down");
    public static By logoutLink = By.cssSelector("a.logout");
    public static By authenticationError = By.cssSelector("div.help-block");

}
