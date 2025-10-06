package co.com.sqa.retotecnico.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class IsReadOnly {
    public static final Target DATE_INPUT = Target.the("campo de fecha")
            .located(By.id("datepicker"));

    public static Question<Boolean> field() {
        return actor -> {
            String readonly = DATE_INPUT.resolveFor(actor).getAttribute("readonly");
            return readonly != null && readonly.equals("true");
        };
    }
}