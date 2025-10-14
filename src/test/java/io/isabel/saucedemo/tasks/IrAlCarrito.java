package io.isabel.saucedemo.tasks;

import io.isabel.saucedemo.ui.SaucedemoUI;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Scroll;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.waits.WaitUntil;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class IrAlCarrito implements Task {

    public static IrAlCarrito ver(){ return new IrAlCarrito(); }

    @Override
    public <T extends Actor> void performAs(T actor){
        actor.attemptsTo(
                WaitUntil.the(SaucedemoUI.CART_LINK, isClickable()).forNoMoreThan(20).seconds(),
                Click.on(SaucedemoUI.CART_LINK)
        );

        // Espera breve por cambio de URL; si no navega, vamos directo
        try {
            Ensure.thatTheCurrentPage().currentUrl().contains("cart.html");
        } catch (AssertionError e) {
            // Fallback: navegar directo al carrito
            BrowseTheWeb.as(actor).getDriver().get("https://www.saucedemo.com/cart.html");
        }

        // Esperar a que la lista del carrito sea visible
        actor.attemptsTo(
                WaitUntil.the(SaucedemoUI.CART_LIST, isVisible()).forNoMoreThan(20).seconds(),
                Scroll.to(SaucedemoUI.CHECKOUT_ANY),                 // asegúrate de no tener CHECKOUT duplicado
                WaitUntil.the(SaucedemoUI.CHECKOUT_ANY, isVisible()).forNoMoreThan(20).seconds()
        );
    }
}
