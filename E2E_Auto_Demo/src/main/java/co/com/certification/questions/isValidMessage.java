package co.com.certification.questions;

import co.com.certification.userinterface.SauceDemoCheckout;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;

public class isValidMessage implements Question<Boolean>{
    private String finalMessage;

    public isValidMessage(String finalMessage) {
        this.finalMessage = finalMessage;
    }

    public static isValidMessage toThe(String finalMessage) {
        return new isValidMessage(finalMessage);
    }

    @Override
    public Boolean answeredBy(Actor actor) {
        boolean result;
        String resultMessage = Text.of(SauceDemoCheckout.COMPLETE_HEADER).answeredBy(actor);

        result = finalMessage.equals(resultMessage);
        return result;
    }
}
