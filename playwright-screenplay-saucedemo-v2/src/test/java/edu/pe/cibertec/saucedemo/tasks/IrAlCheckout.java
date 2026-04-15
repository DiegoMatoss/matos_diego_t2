package edu.pe.cibertec.saucedemo.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import edu.pe.cibertec.saucedemo.ui.CarritoPage;

public class IrAlCheckout implements Task {

    public static IrAlCheckout ahora() {
        return Tasks.instrumented(IrAlCheckout.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(CarritoPage.BOTON_CHECKOUT)
        );
    }

}