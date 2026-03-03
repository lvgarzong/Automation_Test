package co.com.certification.stepdefinitions;

import co.com.certification.questions.isValidMessage;
import co.com.certification.tasks.AddToCart;
import co.com.certification.tasks.FillTheForm;
import co.com.certification.tasks.Login;
import co.com.certification.tasks.OpenUp;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.GivenWhenThen;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;

public class SauceDemoStepDefinitions {

    @Before
    public void setStage(){
        OnStage.setTheStage(new OnlineCast());
    }

    @Given("I authenticate on saucedemo page")
    public void iAutenticateOnSaucedemoPage() {
        OnStage.theActorCalled("Laura").wasAbleTo(OpenUp.thePage(),(Login.onThePage()));
    }

    @When("I select (.*) items and add them to the cart$")
    public void iSelectXItemsAndAddThemToTheCar(int numberOfItems) {
        OnStage.theActorInTheSpotlight().attemptsTo(AddToCart.the(numberOfItems));
    }

    @Then("I Complete the checkout with first name (.*), last name (.*) and Zip (.*)$")
    public void iCompleteTheCheckoutWithInfo(String first_name, String last_name, String zip) {
        OnStage.theActorInTheSpotlight().attemptsTo(FillTheForm.with(first_name, last_name, zip));
    }

    @And("I validate the (.*) message$")
    public void iValidateTheMessage(String finalMessage) {
        OnStage.theActorInTheSpotlight().should(GivenWhenThen.seeThat(isValidMessage.toThe(finalMessage)));
    }
}
