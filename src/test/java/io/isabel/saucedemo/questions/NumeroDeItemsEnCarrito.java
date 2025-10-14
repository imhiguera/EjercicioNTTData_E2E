package io.isabel.saucedemo.questions;

import io.isabel.saucedemo.ui.SaucedemoUI;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import java.util.Collection;

import java.util.List;

public class NumeroDeItemsEnCarrito implements Question<Integer> {
    public static NumeroDeItemsEnCarrito valor() { return new NumeroDeItemsEnCarrito(); }

    @Override
    public Integer answeredBy(Actor actor) {
        // ✅ Resolver la Question con asksFor(...)
        Collection<String> nombres = actor.asksFor(Text.ofEach(SaucedemoUI.CART_ITEM_NAMES));
        return nombres.size();
    }
}
