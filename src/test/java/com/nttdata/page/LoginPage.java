package com.nttdata.page;

import org.openqa.selenium.By;
import com.nttdata.core.DriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {


    private WebDriver driver;
    private WebDriverWait wait;
    public static By loginLink = By.xpath("//a[contains(@href, 'login')]");
    private By usernameInput = By.id("field-email");
    private By passwordInput = By.id("field-password");
    private By signInButton = By.id("submit-login");

    public LoginPage(){
        this.driver = DriverManager.getDriver();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    // Nuevo método para hacer clic en el enlace inicial de "Sign in"
    public void clickInitialSignInLink() {
        wait.until(ExpectedConditions.elementToBeClickable(loginLink)).click();
    }
    public void enterCredentials(String username, String password) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(usernameInput)).sendKeys(username);
        driver.findElement(passwordInput).sendKeys(password);
    }

    public void clickSignInButton() {
        driver.findElement(signInButton).click();
    }
}