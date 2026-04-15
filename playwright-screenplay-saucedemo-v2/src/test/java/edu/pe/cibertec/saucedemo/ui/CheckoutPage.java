package edu.pe.cibertec.saucedemo.ui;

import net.serenitybdd.screenplay.targets.Target;

public class CheckoutPage {

    public static final Target FIRST_NAME = Target.the("First Name")
            .locatedBy("#first-name");

    public static final Target LAST_NAME = Target.the("Last Name")
            .locatedBy("#last-name");

    public static final Target POSTAL_CODE = Target.the("Postal Code")
            .locatedBy("#postal-code");

    public static final Target CONTINUE_BUTTON = Target.the("Continue button")
            .locatedBy("#continue");

    public static final Target FINISH_BUTTON = Target.the("Finish button")
            .locatedBy("#finish");

    public static final Target ITEM_TOTAL = Target.the("Item total")
            .locatedBy(".summary_subtotal_label");

    public static final Target CONFIRMATION_MESSAGE = Target.the("Confirmation message")
            .locatedBy(".complete-header");

    public static final Target ERROR_MESSAGE = Target.the("Error message")
            .locatedBy("[data-test='error']");
}