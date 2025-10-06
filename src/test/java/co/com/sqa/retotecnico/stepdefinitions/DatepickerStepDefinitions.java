package co.com.sqa.retotecnico.stepdefinitions;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.hamcrest.Matchers;
import org.junit.Assert;

import co.com.sqa.retotecnico.questions.IsReadOnly;
import co.com.sqa.retotecnico.questions.SelectedDate;
import co.com.sqa.retotecnico.tasks.AttemptManualInput;
import co.com.sqa.retotecnico.tasks.ClickDateInput;
import co.com.sqa.retotecnico.tasks.NavigateToNextMonth;
import co.com.sqa.retotecnico.tasks.OpenThePage;
import co.com.sqa.retotecnico.tasks.SelectDay;
import co.com.sqa.retotecnico.tasks.SwitchToCalendarFrame;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actors.OnStage;

public class DatepickerStepDefinitions {

    private Actor andres;
    private static final DateTimeFormatter UI_FORMAT = DateTimeFormatter.ofPattern("MM/dd/yy");

    @Dado("que el usuario abre la página del Datepicker")
    public void abrirPagina() {
        andres = OnStage.theActorCalled("Andres");
        andres.attemptsTo(OpenThePage.datepicker());
    }

    @Y("cambia al iframe del calendario")
    public void cambiaIframe() {
        andres.attemptsTo(SwitchToCalendarFrame.now());
    }

    @Cuando("hace clic en el campo de selección de fecha")
    public void haceClicCampoFecha() {
        andres.attemptsTo(ClickDateInput.now());
    }

    @Y("selecciona el día {int} del mes actual")
    public void seleccionaDiaMesActual(Integer dia) {
        andres.attemptsTo(SelectDay.ofMonth(String.valueOf(dia)));
    }

    @Entonces("debería ver la fecha seleccionada en el campo de texto")
    public void validarFechaSeleccionada() {
        String actual = SelectedDate.value().answeredBy(andres);
        Assert.assertThat("La fecha en el input no está presente",
                actual, Matchers.not(Matchers.isEmptyString()));
    }

    @Y("navega al próximo mes")
    public void navegaProximoMes() {
        andres.attemptsTo(NavigateToNextMonth.now());
    }

    @Y("selecciona el día {int} del próximo mes")
    public void seleccionaDiaProximoMes(Integer dia) {
        andres.attemptsTo(SelectDay.ofMonth(String.valueOf(dia)));
    }

    @Cuando("intenta ingresar una fecha manualmente")
    public void intentaIngresarFechaManual() {
        andres.attemptsTo(AttemptManualInput.withText("01/01/30"));
    }

    @Entonces("el campo no debería permitir edición manual")
    public void elCampoNoDeberiaPermitirEdicionManual() {
        Boolean readonly = IsReadOnly.field().answeredBy(andres);
        Assert.assertTrue("El campo parece permitir edición manual (no es readonly)", readonly);
    }
}