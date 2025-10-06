package co.com.sqa.retotecnico.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class SelectedDate {
    public static final Target DATE_INPUT = Target.the("campo de fecha")
            .located(By.id("datepicker"));

    public static Question<String> value() {
        return actor -> DATE_INPUT.resolveFor(actor).getValue();
    }
}