package edu.pe.cibertec.saucedemo.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class CarritoPage {
    // Botones dinámicos basados en el nombre del producto (asumiendo formato de ID de SauceDemo)
    public static final Target BOTON_AGREGAR = Target.the("botón agregar al carrito")
            .locatedBy("//div[text()='{0}']/ancestor::div[@class='inventory_item']//button[contains(@id, 'add-to-cart')]");

    public static final Target BOTON_ELIMINAR = Target.the("botón eliminar del carrito")
            .locatedBy("//div[text()='{0}']/ancestor::div[@class='inventory_item']//button[contains(@id, 'remove')]");

    public static final Target CONTADOR_CARRITO = Target.the("contador del carrito")
            .locatedBy(".shopping_cart_badge");

    public static final Target NOMBRE_PRODUCTO_EN_LISTA = Target.the("producto en el carrito")
            .locatedBy(".inventory_item_name");

    public static final Target BOTON_CARRITO_LINK = Target.the("icono del carrito")
            .locatedBy(".shopping_cart_link");


    public static final Target BOTON_CHECKOUT = Target.the("Checkout button")
            .locatedBy("#checkout");


}