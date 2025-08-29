package com.nttdata.stepsdefinitions;

import io.cucumber.java.PendingException;
import io.cucumber.java.es.Y;
import com.nttdata.core.DriverManager;
import com.nttdata.steps.ProductSteps;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
public class ProductDefinitions {
    private ProductSteps productSteps;
    private static final String URL = "https://qalab.bensg.com/store";
    private int quantityAdded; // Variable para almacenar la cantidad agregada
    public ProductDefinitions(){
        this.productSteps = new ProductSteps();
    }

    @Given("estoy en la página de la tienda")
    public void estoyEnLaPaginaDeLaTienda() {
        DriverManager.getDriver().get(URL);
        DriverManager.screenShot();
    }

    @Given("me logueo con mi usuario {string} y clave {string}")
    public void meLogueoConMiUsuarioYClave(String username, String password) {
        productSteps.logIn(username, password);
        DriverManager.screenShot();
    }

    @When("navego a la categoria {string} y subcategoria {string}")
    public void navegoALaCategoriaYSubcategoria(String category, String subCategory) {
        productSteps.navigateToProductCategory(category, subCategory);
        DriverManager.screenShot();
    }

    @When("agrego {int} unidades del primer producto al carrito")
    public void agregoUnidadesDelPrimerProductoAlCarrito(int quantity) {
        this.quantityAdded = quantity;
        productSteps.addProductToCart(this.quantityAdded);
        DriverManager.screenShot();
    }

    @Then("valido en el popup la confirmación del producto agregado")
    public void validoEnElPopupLaConfirmacionDelProductoAgregado() {
        productSteps.validatePopupConfirmation();
        DriverManager.screenShot();
    }

    @Then("valido en el popup que el monto total sea calculado correctamente")
    public void validoEnElPopupQueElMontoTotalSeaCalculadoCorrectamente() {
        productSteps.validatePopupTotalAmount(this.quantityAdded); // Cantidad de unidades agregadas
        DriverManager.screenShot();
    }

    @When("finalizo la compra")
    public void finalizoLaCompra() {
        productSteps.finalizePurchase();
        DriverManager.screenShot();
    }

    @Then("valido el titulo de la pagina del carrito")
    public void validoElTituloDeLaPaginaDelCarrito() {
        productSteps.validateCartPageTitle();
        DriverManager.screenShot();
    }

    @Then("vuelvo a validar el calculo de precios en el carrito")
    public void vuelvoAValidarElCalculoDePreciosEnElCarrito() {
        productSteps.validateCartTotalPrice(); // Cantidad de unidades agregadas
        DriverManager.screenShot();
    }
}
