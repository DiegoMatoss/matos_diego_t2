package edu.pe.cibertec.saucedemo.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.questions.Text;
import edu.pe.cibertec.saucedemo.ui.CheckoutPage;

import static org.junit.Assert.assertTrue;

public class VerificarResumen implements Task {

    private String totalEsperado;

    public VerificarResumen(String totalEsperado) {
        this.totalEsperado = totalEsperado;
    }

    public static VerificarResumen conTotal(String totalEsperado) {
        return Tasks.instrumented(VerificarResumen.class, totalEsperado);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        String texto = Text.of(CheckoutPage.ITEM_TOTAL).answeredBy(actor);

        assertTrue("El total no coincide",
                texto.contains(totalEsperado));
    }
}