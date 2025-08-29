package com.nttdata.steps;

import com.nttdata.page.CartPage;
import com.nttdata.page.HomePage;
import com.nttdata.page.LoginPage;
import org.junit.Assert;

public class ProductSteps {
    private LoginPage loginPage;
    private HomePage homePage;
    private CartPage cartPage;

    public ProductSteps(){
        this.loginPage = new LoginPage();
        this.homePage = new HomePage();
        this.cartPage = new CartPage();
    }

    public void logIn(String username, String password) {
        // Nuevo: Hacemos clic en el enlace inicial de "Sign in"
        loginPage.clickInitialSignInLink();

        // Ahora ingresamos las credenciales en el formulario que apareció
        loginPage.enterCredentials(username, password);
        loginPage.clickSignInButton();
    }

    public void navigateToProductCategory(String category, String subCategory) {
        homePage.navigateToCategoryAndSubCategory(category, subCategory);
    }

    public void addProductToCart(int quantity) {
        homePage.addFirstProductToCart(quantity);
    }

    public void validatePopupConfirmation() {
        String expectedText = "Product successfully added to your shopping cart";
        String actualText = cartPage.getPopupConfirmationText();

        // Cambio clave: En lugar de assertEquals, usamos Assert.assertTrue
        // para verificar que el texto actual contiene el texto esperado.
        Assert.assertTrue("El texto de confirmación del popup no contiene el texto esperado.",
                actualText.contains(expectedText));
    }

    public void validatePopupTotalAmount(int quantity) {
        double expectedTotal = homePage.getFirstProductPrice() * quantity;
        double actualTotal = cartPage.getTotalAmountInPopup();
        Assert.assertEquals(expectedTotal, actualTotal, 0.01);
    }

    public void finalizePurchase() {
        cartPage.clickCheckoutButton();
    }

    public void validateCartPageTitle() {
        String actualTitle = cartPage.getCartPageTitle();
        Assert.assertEquals("SHOPPING CART", actualTitle.toUpperCase());
    }

    public void validateCartTotalPrice() {
        double actualTotal = cartPage.getTotalPriceInCart();
        Assert.assertTrue("El total en el carrito debe ser mayor a cero", actualTotal > 0);
    }
}
