package co.com.certification.userinterface;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class SauceDemoCheckout extends PageObject {

    public static final Target SHOPPING_CART =
            Target.the("Shopping cart link")
                    .locatedBy("[data-test='shopping-cart-link']");


    public static final Target FIRST_NAME_FIELD =
            Target.the("First name field")
                    .locatedBy("[data-test='firstName']");

    public static final Target LAST_NAME_FIELD =
            Target.the("Last name field")
                    .locatedBy("[data-test='lastName']");


    public static final Target POSTAL_CODE_FIELD =
            Target.the("Postal code field")
                    .locatedBy("[data-test='postalCode']");


    public static final Target CONTINUE_BUTTON =
            Target.the("Continue button")
                    .locatedBy("[data-test='continue']");


    public static final Target FINISH_BUTTON =
            Target.the("Finish button")
                    .locatedBy("[data-test='finish']");


    public static final Target COMPLETE_HEADER =
            Target.the("Order complete header")
                    .locatedBy("[data-test='complete-header']");


    public static final Target CHECKOUT_BUTTON =
            Target.the("Checkout button")
                    .locatedBy("[data-test='checkout']");

}
