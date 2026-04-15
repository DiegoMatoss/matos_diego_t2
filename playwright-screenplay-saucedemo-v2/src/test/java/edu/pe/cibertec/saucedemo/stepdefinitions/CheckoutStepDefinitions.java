package edu.pe.cibertec.saucedemo.stepdefinitions;

import edu.pe.cibertec.saucedemo.tasks.IrAlCheckout;
import io.cucumber.java.en.*;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.questions.Text;
import edu.pe.cibertec.saucedemo.tasks.CompletarCheckout;
import edu.pe.cibertec.saucedemo.tasks.VerificarResumen;
import edu.pe.cibertec.saucedemo.ui.CheckoutPage;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.containsString;

public class CheckoutStepDefinitions {

    Actor alice = Actor.named("Alice");

    @When("she proceeds to checkout with first name {string}, last name {string} and postal code {string}")
    public void completarCheckout(String firstName, String lastName, String postalCode) {
        alice.attemptsTo(
                CompletarCheckout.conDatos(firstName, lastName, postalCode)
        );
    }

    @And("she verifies the order summary shows item total {string}")
    public void verificarResumen(String total) {
        alice.attemptsTo(
                VerificarResumen.conTotal(total)
        );
    }

    @And("she completes the order")
    public void completarOrden() {
        alice.attemptsTo(
                Click.on(CheckoutPage.FINISH_BUTTON)
        );
    }

    @Then("she should see the confirmation message {string}")
    public void verificarConfirmacion(String mensaje) {
        alice.should(
                seeThat(Text.of(CheckoutPage.CONFIRMATION_MESSAGE),
                        containsString(mensaje))
        );
    }

    @Then("she should see the error message {string}")
    public void verificarError(String error) {
        alice.should(
                seeThat(
                        net.serenitybdd.screenplay.questions.Text.of(CheckoutPage.ERROR_MESSAGE),
                        containsString(error)
                )
        );
    }

    @And("the checkout form should remain visible")
    public void formularioVisible() {
        alice.should(
                seeThat(Text.of(CheckoutPage.FIRST_NAME),
                        containsString(""))
        );
    }

    @And("she proceeds to checkout")
    public void irAlCheckout() {
        alice.attemptsTo(
                IrAlCheckout.ahora()
        );
    }



}