package co.com.sqa.retotecnico.tasks;

import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Switch;

public class SwitchToCalendarFrame {
    public static Task now() {
        return Task.where("{0} cambia al iframe del calendario",
                Switch.toFrame(0)
        );
    }
}