package co.com.certification.tasks;

import co.com.certification.userinterface.SauceDemoCheckout;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class FillTheForm implements Task {

    private final String firstName;
    private final String lastName;
    private final String zip;

    public FillTheForm(String firstName, String lastName, String zip) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.zip = zip;
    }

    public static FillTheForm with(String firstName, String lastName, String zip) {
        return Tasks.instrumented(FillTheForm.class, firstName, lastName, zip);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Enter.theValue(firstName).into(SauceDemoCheckout.FIRST_NAME_FIELD),
                Enter.theValue(lastName).into(SauceDemoCheckout.LAST_NAME_FIELD),
                Enter.theValue(zip).into(SauceDemoCheckout.POSTAL_CODE_FIELD),
                Click.on(SauceDemoCheckout.CONTINUE_BUTTON),
                WaitUntil.the(SauceDemoCheckout.FINISH_BUTTON, isVisible())
                        .forNoMoreThan(10).seconds(),
                Click.on(SauceDemoCheckout.FINISH_BUTTON)
        );

    }
}
