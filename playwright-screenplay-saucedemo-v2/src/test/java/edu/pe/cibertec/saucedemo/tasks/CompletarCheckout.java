package edu.pe.cibertec.saucedemo.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.Click;
import edu.pe.cibertec.saucedemo.ui.CheckoutPage;

public class CompletarCheckout implements Task {

    private String firstName;
    private String lastName;
    private String postalCode;

    public CompletarCheckout(String firstName, String lastName, String postalCode) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.postalCode = postalCode;
    }

    public static CompletarCheckout conDatos(String firstName, String lastName, String postalCode) {
        return Tasks.instrumented(CompletarCheckout.class, firstName, lastName, postalCode);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        if (!firstName.isEmpty()) {
            actor.attemptsTo(
                    Enter.theValue(firstName).into(CheckoutPage.FIRST_NAME)
            );
        }

        if (!lastName.isEmpty()) {
            actor.attemptsTo(
                    Enter.theValue(lastName).into(CheckoutPage.LAST_NAME)
            );
        }

        if (!postalCode.isEmpty()) {
            actor.attemptsTo(
                    Enter.theValue(postalCode).into(CheckoutPage.POSTAL_CODE)
            );
        }

        actor.attemptsTo(
                Click.on(CheckoutPage.CONTINUE_BUTTON)
        );

    }
}