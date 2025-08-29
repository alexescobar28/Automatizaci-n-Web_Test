package com.nttdata.page;

import com.nttdata.core.DriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.WebElement;
import java.time.Duration;

public class CartPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Locators para el pop-up de confirmación
    // Antes: private By cartModalActive = By.cssSelector("#blockcart-modal.show");
    // Ahora: más flexible para detectar el modal aunque no tenga la clase 'show'
    private By cartModalActive = By.cssSelector("#blockcart-modal, .modal.show, .modal.fade.show");
    private By popupTitle = By.xpath("//div[contains(@class, 'modal-title')]/h4");
    // Selector correcto para el precio total en el popup
    private By totalAmountInPopup = By.cssSelector("#blockcart-modal .product-total .value");
    private By checkoutButton = By.cssSelector("div.cart-content-btn a");

    // Locators para la página del carrito
    private By pageTitle = By.cssSelector("h1");
    // Selector corregido para el precio total en el carrito
    private By totalPriceInCart = By.cssSelector("#main .cart-summary-line.cart-total > span.value");

    public CartPage(){
        this.driver = DriverManager.getDriver();
        // Aumentamos el tiempo de espera a 15 segundos para mayor flexibilidad
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public String getPopupConfirmationText() {
        // Esperamos a que el modal activo sea visible (más flexible)
        WebElement modal = wait.until(ExpectedConditions.visibilityOfElementLocated(cartModalActive));

        // Buscamos el título dentro del modal visible, usando búsqueda relativa
        WebElement titleElement = modal.findElement(By.xpath(".//h4"));
        return titleElement.getText();
    }

    public double getTotalAmountInPopup() {
        WebElement amountElement = wait.until(ExpectedConditions.visibilityOfElementLocated(totalAmountInPopup));
        String amountText = amountElement.getText();
        // Elimina moneda y caracteres no numéricos
        amountText = amountText.replaceAll("[^\\d.]", "");
        return Double.parseDouble(amountText);
    }

    public void clickCheckoutButton() {
        wait.until(ExpectedConditions.elementToBeClickable(checkoutButton)).click();
    }

    public String getCartPageTitle() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(pageTitle));
        return driver.findElement(pageTitle).getText();
    }

    public double getTotalPriceInCart() {
        WebElement priceElement = wait.until(ExpectedConditions.visibilityOfElementLocated(totalPriceInCart));
        String priceText = priceElement.getText();
        priceText = priceText.replaceAll("[^\\d.]", "");
        return Double.parseDouble(priceText);
    }
}