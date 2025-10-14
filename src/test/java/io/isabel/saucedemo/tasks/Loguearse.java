package io.isabel.saucedemo.tasks;
import io.isabel.saucedemo.ui.SaucedemoUI;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.WaitUntil;
import net.serenitybdd.screenplay.ensure.Ensure;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
public class Loguearse implements Task {
    private final String user; private final String pass;
    public Loguearse(String user, String pass){ this.user=user; this.pass=pass; }
    public static Loguearse conCredenciales(String user, String pass){ return new Loguearse(user, pass); }
    public <T extends Actor> void performAs(T actor){
        actor.attemptsTo(
            WaitUntil.the(SaucedemoUI.USERNAME, isVisible()).forNoMoreThan(20).seconds(),
            Enter.theValue(user).into(SaucedemoUI.USERNAME),
            Enter.theValue(pass).into(SaucedemoUI.PASSWORD),
            Click.on(SaucedemoUI.LOGIN_BUTTON),
            WaitUntil.the(SaucedemoUI.INVENTORY_LIST, isVisible()).forNoMoreThan(20).seconds()
        );
        Ensure.thatTheCurrentPage().currentUrl().contains("inventory.html");
    }
}