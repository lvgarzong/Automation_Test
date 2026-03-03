package co.com.certification.userinterface;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;

public class SauceDemoInventory extends PageObject {

    public static final Target ADD_TO_CART_BUTTONS =
            Target.the("Botones 'Add to cart'")
                    .locatedBy("[data-test='inventory-list'] [data-test='inventory-item'] button[data-test^='add-to-cart-']");

    public static final Target ADD_TO_CART_BUTTON_AT =
            Target.the("Botón 'Add to cart' #{0}")
                    .locatedBy("(//div[@data-test='inventory-item']//button[starts-with(@data-test,'add-to-cart-')])[{0}]");

}
