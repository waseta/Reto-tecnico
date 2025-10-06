package co.com.sqa.retotecnico.tasks;

import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class ClickDateInput {
    public static final Target DATE_INPUT = Target.the("campo de fecha")
            .located(By.id("datepicker"));

    public static Task now() {
        return Task.where("{0} hace clic en el campo de fecha",
                Click.on(DATE_INPUT)
        );
    }
}