package io.isabel.saucedemo.tasks;
import io.isabel.saucedemo.ui.SaucedemoUI;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Scroll;
import net.serenitybdd.screenplay.waits.WaitUntil;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;

public class AgregarProducto implements Task {
    public static AgregarProducto backpackYBikeLight(){ return new AgregarProducto(); }
    public <T extends Actor> void performAs(T actor){
        actor.attemptsTo(
                WaitUntil.the(SaucedemoUI.ADD_BACKPACK, isClickable()).forNoMoreThan(20).seconds(),
                Scroll.to(SaucedemoUI.ADD_BACKPACK),
                Click.on(SaucedemoUI.ADD_BACKPACK),

                WaitUntil.the(SaucedemoUI.ADD_BIKE_LIGHT, isClickable()).forNoMoreThan(20).seconds(),
                Scroll.to(SaucedemoUI.ADD_BIKE_LIGHT),
                Click.on(SaucedemoUI.ADD_BIKE_LIGHT)
        );
    }
}