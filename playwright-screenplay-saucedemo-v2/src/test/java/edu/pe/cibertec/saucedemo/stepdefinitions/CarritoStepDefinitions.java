package edu.pe.cibertec.saucedemo.stepdefinitions;

import edu.pe.cibertec.saucedemo.tasks.*;
import edu.pe.cibertec.saucedemo.ui.CarritoPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.questions.Text;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.hamcrest.Matchers.*;

public class CarritoStepDefinitions {

    @And("she adds the product {string} to the cart")
    public void addsProductToCart(String producto) {
        theActorInTheSpotlight().attemptsTo(AgregarAlCarrito.elProducto(producto));
    }

    @And("she removes the product {string} from the cart")
    public void removesProductFromCart(String producto) {
        theActorInTheSpotlight().attemptsTo(EliminarDelCarrito.elProducto(producto));
    }

    @Then("the cart icon should display {string}")
    public void cartIconShouldDisplay(String cantidad) {
        theActorInTheSpotlight().should(
                seeThat(Text.of(CarritoPage.CONTADOR_CARRITO), is(cantidad))
        );
    }

    @And("the cart should contain {string} and {string}")
    public void cartShouldContainTwoProducts(String p1, String p2) {
        theActorInTheSpotlight().attemptsTo(Click.on(CarritoPage.BOTON_CARRITO_LINK));
        theActorInTheSpotlight().should(
                seeThat(Text.ofEach(CarritoPage.NOMBRE_PRODUCTO_EN_LISTA), hasItems(p1, p2))
        );
    }

    @And("the cart should only contain {string}")
    public void cartShouldOnlyContainOne(String producto) {
        theActorInTheSpotlight().attemptsTo(Click.on(CarritoPage.BOTON_CARRITO_LINK));
        theActorInTheSpotlight().should(
                seeThat(Text.ofEach(CarritoPage.NOMBRE_PRODUCTO_EN_LISTA), contains(producto))
        );
    }
}