package com.nttdata.page;

import com.nttdata.core.DriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;
public class HomePage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Selector para categorías principales
    private By categoryLink = By.cssSelector("ul.top-menu > li.category > a.dropdown-item");
    // Selector para subcategorías (menú desplegado)
    private By subCategoryLink = By.cssSelector("ul.category-sub-menu > li > a");
    private By product = By.cssSelector("div.products article a");

    private By quantityInput = By.id("quantity_wanted");
    private By addToCartButton = By.xpath("//button[@data-button-action='add-to-cart']");
    private By productPrice = By.cssSelector("span.price, span.current-price");


    public HomePage(){
        this.driver = DriverManager.getDriver();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    }

    public void navigateToCategoryAndSubCategory(String category, String subCategory) {
        // Encontrar la categoría principal y hacer hover y clic
        List<WebElement> categories = driver.findElements(categoryLink);
        Actions actions = new Actions(driver);
        for (WebElement cat : categories) {
            if (cat.getText().trim().equalsIgnoreCase(category)) {
                actions.moveToElement(cat).perform();
                cat.click();
                break;
            }
        }
        // Esperar a que el menú de subcategorías esté visible
        WebDriverWait subMenuWait = new WebDriverWait(driver, Duration.ofSeconds(10));
        subMenuWait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("ul.category-sub-menu")));
        // Encontrar la subcategoría y hacer clic
        List<WebElement> subCategories = driver.findElements(subCategoryLink);
        for (WebElement subCat : subCategories) {
            if (subCat.getText().trim().equalsIgnoreCase(subCategory)) {
                subCat.click();
                break;
            }
        }
    }

    public void addFirstProductToCart(int quantity) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(product));
        driver.findElement(product).click();

        // Espera a que el campo de cantidad sea clickeable
        WebElement quantityField = wait.until(ExpectedConditions.elementToBeClickable(quantityInput));


        quantityField.sendKeys(Keys.chord(Keys.CONTROL, "a"));

        // 2. Enviar el nuevo valor, que sobrescribirá el texto seleccionado.
        quantityField.sendKeys(String.valueOf(quantity));

        wait.until(ExpectedConditions.elementToBeClickable(addToCartButton)).click();
    }

    public double getFirstProductPrice() {
        // Intentar varios selectores para el precio en la página de detalle del producto
        String[] selectors = {
            "div.product-price-and-shipping span.price",
            "span.price",
            "span.current-price",
            "div.product-prices span.price",
            "*[class*='price']"
        };
        for (String selector : selectors) {
            List<WebElement> prices = driver.findElements(By.cssSelector(selector));
            for (WebElement price : prices) {
                if (price.isDisplayed()) {
                    String priceText = price.getText().replace("$", "").replaceAll("[^\\d.]", "");
                    if (!priceText.isEmpty()) {
                        return Double.parseDouble(priceText);
                    }
                }
            }
        }
        throw new RuntimeException("No se encontró ningún precio visible de producto.");
    }
}
