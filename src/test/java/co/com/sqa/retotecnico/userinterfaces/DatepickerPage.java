package co.com.sqa.retotecnico.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class DatepickerPage {
    public static final Target IFRAME_CALENDAR = Target.the("iframe del calendario")
            .located(By.cssSelector(".demo-frame"));
    public static final Target CAMPO_FECHA = Target.the("campo de selección de fecha")
            .located(By.id("datepicker"));
    public static final Target BOTON_NEXT = Target.the("botón para cambiar al próximo mes")
            .located(By.cssSelector(".ui-datepicker-next"));
    public static Target DIA(String dia) {
        return Target.the("día " + dia)
                .located(By.xpath("//table[contains(@class,'ui-datepicker-calendar')]//a[normalize-space()='" + dia + "']"));
    }
}
