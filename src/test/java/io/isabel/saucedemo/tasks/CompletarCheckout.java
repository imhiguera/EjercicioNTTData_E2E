package io.isabel.saucedemo.tasks;
import io.isabel.saucedemo.ui.SaucedemoUI;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.WaitUntil;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
public class CompletarCheckout implements Task {
    private final String nombre, apellido, postal;
    public CompletarCheckout(String n, String a, String p){ this.nombre=n; this.apellido=a; this.postal=p; }
    public static CompletarCheckout conDatos(String n, String a, String p){ return new CompletarCheckout(n,a,p); }
    public <T extends Actor> void performAs(T actor){
        actor.attemptsTo(
            WaitUntil.the(SaucedemoUI.CHECKOUT_ANY, isClickable()).forNoMoreThan(20).seconds(),
            Click.on(SaucedemoUI.CHECKOUT_ANY),
            WaitUntil.the(SaucedemoUI.FIRST_NAME, isVisible()).forNoMoreThan(20).seconds(),
            Enter.theValue(nombre).into(SaucedemoUI.FIRST_NAME),
            Enter.theValue(apellido).into(SaucedemoUI.LAST_NAME),
            Enter.theValue(postal).into(SaucedemoUI.POSTAL_CODE),
            Click.on(SaucedemoUI.CONTINUE)
        );
    }
}