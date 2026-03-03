package co.com.certification.tasks;

import co.com.certification.userinterface.SauceDemoPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;

public class Login implements Task {

    public static Login onThePage() {
        return Tasks.instrumented(Login.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Enter.theValue("standard_user").into(SauceDemoPage.INPUT_USERNAME),
                Enter.theValue("secret_sauce").into(SauceDemoPage.INPUT_PASSWORD),
                Click.on(SauceDemoPage.LOGIN_BUTTON));
    }
}
