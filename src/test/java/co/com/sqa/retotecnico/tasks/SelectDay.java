package co.com.sqa.retotecnico.tasks;

import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class SelectDay {
    public static Target DAY_OF_MONTH(String day) {
        return Target.the("día " + day + " del mes")
                .located(By.xpath("//a[text()='" + day + "']"));
    }

    public static Task ofMonth(String day) {
        return Task.where("{0} selecciona el día " + day + " del mes",
                Click.on(DAY_OF_MONTH(day))
        );
    }
}