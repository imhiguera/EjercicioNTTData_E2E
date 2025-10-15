package io.isabel.saucedemo.stepdefinitions;

import io.cucumber.java.Before;
import io.cucumber.java.en.*;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.isabel.saucedemo.tasks.*;
import io.isabel.saucedemo.questions.NumeroDeItemsEnCarrito;
import io.isabel.saucedemo.ui.SaucedemoUI;
import net.serenitybdd.screenplay.ensure.Ensure;

/**
 * Step Definitions que reutilizan las Tasks/Questions/UI existentes en tu proyecto.
 * No requieren DI; el navegador se levanta en @Before para el actor "Isabel".
 */
public class CompraSteps {

    private static WebDriver driver;
    private static Actor isabel;

    @Before
    public void setUp() {
        if (driver == null) {
            driver = new ChromeDriver();
            isabel = Actor.named("Isabel").whoCan(BrowseTheWeb.with(driver));
        }
    }

    @Given("que Isabel abre la web de SauceDemo")
    public void abrirWeb() {
        driver.get("https://www.saucedemo.com/");
    }

    @When("inicia sesión como {string} con password {string}")
    public void login(String user, String pass) {
        isabel.attemptsTo(Loguearse.conCredenciales(user, pass));
    }

    @When("agrega la mochila y la luz de bicicleta al carrito")
    public void agregaProductos() {
        isabel.attemptsTo(AgregarProducto.backpackYBikeLight());
    }

    @When("abre el carrito")
    public void abrirCarrito() {
        isabel.attemptsTo(IrAlCarrito.ver());
    }

    @Then("el carrito debe tener {int} items")
    public void carritoDebeTener(int cantidad) {
        Ensure.that(NumeroDeItemsEnCarrito.valor()).isEqualTo(cantidad);
    }

    @When("completa el checkout con {string} {string} {string}")
    public void completarCheckout(String nombre, String apellido, String postal) {
        isabel.attemptsTo(CompletarCheckout.conDatos(nombre, apellido, postal));
    }

    @When("finaliza la compra")
    public void finalizarCompra() {
        isabel.attemptsTo(FinalizarCompra.ahora());
    }

    @Then("debería ver el mensaje de confirmación {string}")
    public void validarMensaje(String esperado) {
        Ensure.that(SaucedemoUI.ORDER_COMPLETE_HEADER).text().containsIgnoringCase(esperado);
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}
