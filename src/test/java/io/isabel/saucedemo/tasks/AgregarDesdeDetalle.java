package io.isabel.saucedemo.tasks;

import io.isabel.saucedemo.ui.SaucedemoUI;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Scroll;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class AgregarDesdeDetalle implements Task {

    private final String producto; // "backpack" o "bike"

    private AgregarDesdeDetalle(String producto) {
        this.producto = producto;
    }

    public static AgregarDesdeDetalle backpack() { return new AgregarDesdeDetalle("backpack"); }
    public static AgregarDesdeDetalle bikeLight() { return new AgregarDesdeDetalle("bike"); }

    @Override
    public <T extends Actor> void performAs(T actor) {
        if (producto.equals("backpack")) {
            actor.attemptsTo(
                    Scroll.to(SaucedemoUI.PRODUCT_NAME_BACKPACK),
                    Click.on(SaucedemoUI.PRODUCT_NAME_BACKPACK),
                    WaitUntil.the(SaucedemoUI.ADD_BACKPACK, isClickable()).forNoMoreThan(20).seconds(),
                    Click.on(SaucedemoUI.ADD_BACKPACK)
            );
        } else {
            actor.attemptsTo(
                    Scroll.to(SaucedemoUI.PRODUCT_NAME_BIKE_LIGHT),
                    Click.on(SaucedemoUI.PRODUCT_NAME_BIKE_LIGHT),
                    WaitUntil.the(SaucedemoUI.ADD_BIKE_LIGHT, isClickable()).forNoMoreThan(20).seconds(),
                    Click.on(SaucedemoUI.ADD_BIKE_LIGHT)
            );
        }

        // Volver a productos
        actor.attemptsTo(
                WaitUntil.the(SaucedemoUI.BACK_TO_PRODUCTS, isClickable()).forNoMoreThan(10).seconds(),
                Click.on(SaucedemoUI.BACK_TO_PRODUCTS),
                WaitUntil.the(SaucedemoUI.INVENTORY_LIST, isVisible()).forNoMoreThan(20).seconds()
        );
    }
}
