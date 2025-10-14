package io.isabel.saucedemo.tests;
import io.isabel.saucedemo.tasks.*;
import io.isabel.saucedemo.ui.SaucedemoUI;
import net.serenitybdd.junit5.SerenityJUnit5Extension;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.ensure.Ensure;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.isabel.saucedemo.questions.NumeroDeItemsEnCarrito;

@ExtendWith(SerenityJUnit5Extension.class)

public class CompraE2ETest {
    private static WebDriver driver;
    private static Actor isabel;
    @BeforeAll static void setup(){
        driver = new ChromeDriver();
        isabel = Actor.named("Isabel").whoCan(BrowseTheWeb.with(driver));
    }
    @AfterAll static void teardown(){ if(driver!=null) driver.quit(); }
    @Test
    void flujoCompraCompleto(){
        driver.get("https://www.saucedemo.com/");
        isabel.attemptsTo(Loguearse.conCredenciales("standard_user","secret_sauce"));

        isabel.attemptsTo(AgregarProducto.backpackYBikeLight());
        isabel.attemptsTo(IrAlCarrito.ver());

        // ✅ Validación robusta de que hay 2 productos en el carrito
        Ensure.that(NumeroDeItemsEnCarrito.valor()).isEqualTo(2);

        isabel.attemptsTo(CompletarCheckout.conDatos("Isabel","Higuera","090101"));
        isabel.attemptsTo(FinalizarCompra.ahora());

        Ensure.that(SaucedemoUI.ORDER_COMPLETE_HEADER).text()
                .containsIgnoringCase("thank you for your order");
    }

}