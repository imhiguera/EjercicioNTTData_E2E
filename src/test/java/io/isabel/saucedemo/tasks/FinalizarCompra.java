package io.isabel.saucedemo.tasks;
import io.isabel.saucedemo.ui.SaucedemoUI;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
public class FinalizarCompra implements Task {
    public static FinalizarCompra ahora(){ return new FinalizarCompra(); }
    public <T extends Actor> void performAs(T actor){
        actor.attemptsTo(
            Click.on(SaucedemoUI.FINISH),
            WaitUntil.the(SaucedemoUI.ORDER_COMPLETE_HEADER, isVisible()).forNoMoreThan(20).seconds()
        );
    }
}