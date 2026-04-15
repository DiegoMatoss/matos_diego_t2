package edu.pe.cibertec.saucedemo.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.questions.Text;
import edu.pe.cibertec.saucedemo.ui.InventoryPage;

import static org.junit.Assert.assertTrue;

public class VerificarSesion implements Task {

    private String tituloEsperado;

    public VerificarSesion(String tituloEsperado) {
        this.tituloEsperado = tituloEsperado;
    }

    public static VerificarSesion conTitulo(String tituloEsperado) {
        return Tasks.instrumented(VerificarSesion.class, tituloEsperado);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        String titulo = Text.of(InventoryPage.TITLE).answeredBy(actor);
        assertTrue("No está logueado",
                titulo.contains(tituloEsperado));
    }
}