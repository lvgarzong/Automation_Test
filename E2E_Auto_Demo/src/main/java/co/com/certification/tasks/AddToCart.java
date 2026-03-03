package co.com.certification.tasks;

import co.com.certification.userinterface.SauceDemoCheckout;
import co.com.certification.userinterface.SauceDemoInventory;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.WaitUntil;

import java.util.concurrent.ThreadLocalRandom;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class AddToCart implements Task {
    private final int numberOfItems;

    public AddToCart(int numberOfItems) {
        this.numberOfItems = numberOfItems;
    }

    public static AddToCart the(int numberOfItems) {
        return Tasks.instrumented(AddToCart.class, numberOfItems);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(SauceDemoInventory.ADD_TO_CART_BUTTONS, isVisible())
                        .forNoMoreThan(10).seconds()
        );

        int remaining = numberOfItems;

        while (remaining > 0) {
            int available = SauceDemoInventory.ADD_TO_CART_BUTTONS.resolveAllFor(actor).size();
            if (available == 0) {
                break;
            }

            String indexToClick;
            int pick = ThreadLocalRandom.current().nextInt(1, available + 1);
            indexToClick = String.valueOf(pick);

            actor.attemptsTo(
                    Click.on(SauceDemoInventory.ADD_TO_CART_BUTTON_AT.of(indexToClick))
            );

            remaining--;
        }

        actor.attemptsTo(Click.on(SauceDemoCheckout.SHOPPING_CART),
                WaitUntil.the(SauceDemoCheckout.CHECKOUT_BUTTON, isVisible())
                        .forNoMoreThan(10).seconds(),
                Click.on(SauceDemoCheckout.CHECKOUT_BUTTON)
        );
    }
}
