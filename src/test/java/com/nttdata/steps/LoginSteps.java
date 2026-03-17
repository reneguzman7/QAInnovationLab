package com.nttdata.steps;

import com.nttdata.page.LoginPage;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginSteps {

    private static final String STORE_URL = "https://qalab.bensg.com/store";
    private static final String STORE_LOGIN_URL = "https://qalab.bensg.com/store/en/login";
    private final WebDriver driver;
    private final WebDriverWait wait;

    public LoginSteps(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public void openStoreHome() {
        this.driver.get(STORE_LOGIN_URL);
        wait.until(webDriver -> !webDriver.findElements(LoginPage.userInput).isEmpty()
                || !webDriver.findElements(LoginPage.accountName).isEmpty()
                || !webDriver.findElements(LoginPage.signInLink).isEmpty());
    }

    public void openLoginForm() {
        if (!driver.findElements(LoginPage.userInput).isEmpty()) {
            return;
        }

        if (!driver.findElements(LoginPage.accountName).isEmpty()) {
            wait.until(ExpectedConditions.elementToBeClickable(LoginPage.logoutLink)).click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(LoginPage.signInLink));
        }

        if (driver.findElements(LoginPage.signInLink).isEmpty()) {
            this.driver.get(STORE_LOGIN_URL);
        } else {
            this.driver.findElement(LoginPage.signInLink).click();
        }
        wait.until(ExpectedConditions.visibilityOfElementLocated(LoginPage.userInput));
    }

    public void typeUser(String user) {
        WebElement userInputElement = wait.until(ExpectedConditions.visibilityOfElementLocated(LoginPage.userInput));
        userInputElement.clear();
        userInputElement.sendKeys(user);
    }

    public void typePassword(String password) {
        WebElement passInputElement = wait.until(ExpectedConditions.visibilityOfElementLocated(LoginPage.passInput));
        passInputElement.clear();
        passInputElement.sendKeys(password);
    }

    public void login() {
        this.driver.findElement(LoginPage.loginButton).click();
    }

    public void ingresoUsuarioYClave(String user, String password) {
        typeUser(user);
        typePassword(password);
        login();
    }

    public void validarLoginExitoso() {
        String accountLabel = wait.until(ExpectedConditions.visibilityOfElementLocated(LoginPage.accountName)).getText();
        Assertions.assertFalse(accountLabel.trim().isEmpty(), "No se mostró el nombre de cuenta luego del login.");
    }

    public void validarLoginFallido(String expectedMessage) {
        String actualError = wait.until(ExpectedConditions.visibilityOfElementLocated(LoginPage.authenticationError)).getText().trim();
        Assertions.assertTrue(actualError.contains(expectedMessage),
                "Mensaje de error inesperado. Actual: " + actualError + " | Esperado contiene: " + expectedMessage);
    }
}
