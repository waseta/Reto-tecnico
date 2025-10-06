package co.com.sqa.retotecnico.tasks;

import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class NavigateToNextMonth {
    public static final Target NEXT_BUTTON = Target.the("botón siguiente mes")
            .located(By.xpath("//a[@title='Next']"));

    public static Task now() {
        return Task.where("{0} navega al próximo mes",
                Click.on(NEXT_BUTTON)
        );
    }
}