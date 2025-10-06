package co.com.sqa.retotecnico.tasks;

import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class AttemptManualInput {
    public static final Target DATE_INPUT = Target.the("campo de fecha")
            .located(By.id("datepicker"));

    public static Task withText(String text) {
        return Task.where("{0} intenta ingresar manualmente: " + text,
                Enter.theValue(text).into(DATE_INPUT)
        );
    }
}