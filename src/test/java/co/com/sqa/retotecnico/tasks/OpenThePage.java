package co.com.sqa.retotecnico.tasks;

import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Open;

public class OpenThePage {
    public static Task datepicker() {
        return Task.where("{0} abre la página del Datepicker",
                Open.url("https://jqueryui.com/datepicker/")
        );
    }
}