package io.isabel.saucedemo.ui;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;
public class SaucedemoUI {
    // Login
    public static final Target USERNAME = Target.the("usuario").located(By.cssSelector("input[data-test='username']"));
    public static final Target PASSWORD = Target.the("password").located(By.cssSelector("input[data-test='password']"));
    public static final Target LOGIN_BUTTON = Target.the("botón login").located(By.cssSelector("input[data-test='login-button']"));
    // Inventario
    public static final Target INVENTORY_LIST = Target.the("lista de productos").located(By.cssSelector(".inventory_list"));
    public static final Target PRODUCT_NAME_BACKPACK = Target.the("nombre Backpack en inventario").located(By.xpath("//div[contains(@class,'inventory_item_name') and contains(.,'Sauce Labs Backpack')]"));
    public static final Target PRODUCT_NAME_BIKE_LIGHT = Target.the("nombre Bike Light en inventario").located(By.xpath("//div[contains(@class,'inventory_item_name') and contains(.,'Sauce Labs Bike Light')]"));
    // Detalle (botones de add/remove por data-test)
    public static final Target ADD_BACKPACK = Target.the("add Backpack").located(By.cssSelector("[data-test='add-to-cart-sauce-labs-backpack']"));
    public static final Target ADD_BIKE_LIGHT = Target.the("add Bike Light").located(By.cssSelector("[data-test='add-to-cart-sauce-labs-bike-light']"));
    public static final Target BACK_TO_PRODUCTS = Target.the("volver a productos").located(By.cssSelector("[data-test='back-to-products']"));
    // Header / Carrito
    public static final Target CART_LINK = Target.the("carrito")
            .located(By.cssSelector("a.shopping_cart_link"));

    public static final Target CART_LIST = Target.the("lista de carrito")
            .located(By.cssSelector(".cart_list"));

    public static final Target CART_ITEMS = Target.the("lineas de carrito")
            .located(By.cssSelector(".cart_item"));

    public static final Target CART_ITEM_NAMES = Target.the("nombres de producto en carrito")
            .located(By.cssSelector(".cart_item .inventory_item_name"));

    public static final Target CHECKOUT_ANY = Target.the("checkout (cualquiera)")
            .located(By.xpath("//button[@data-test='checkout' or @id='checkout' or @name='checkout']"));

    // Carrito

    public static final Target CART_ITEM_NAME_BP = Target.the("item Backpack en carrito").located(By.xpath("//div[contains(@class,'inventory_item_name') and contains(.,'Sauce Labs Backpack')]"));
    public static final Target CART_ITEM_NAME_BL = Target.the("item Bike Light en carrito").located(By.xpath("//div[contains(@class,'inventory_item_name') and contains(.,'Sauce Labs Bike Light')]"));
    // Checkout: Your Information
    public static final Target FIRST_NAME = Target.the("nombre").located(By.cssSelector("[data-test='firstName']"));
    public static final Target LAST_NAME = Target.the("apellido").located(By.cssSelector("[data-test='lastName']"));
    public static final Target POSTAL_CODE = Target.the("código postal").located(By.cssSelector("[data-test='postalCode']"));
    public static final Target CONTINUE = Target.the("continuar").located(By.cssSelector("[data-test='continue']"));
    // Finish
    public static final Target FINISH = Target.the("finalizar").located(By.cssSelector("[data-test='finish']"));
    public static final Target ORDER_COMPLETE_HEADER = Target.the("mensaje de orden completa").located(By.cssSelector("[data-test='complete-header']"));
}