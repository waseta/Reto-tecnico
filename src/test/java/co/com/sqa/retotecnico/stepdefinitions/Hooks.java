package co.com.sqa.retotecnico.stepdefinitions;

import io.cucumber.java.Before;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;

public class Hooks {

    @Before
    public void configurarEscenario() {
        OnStage.setTheStage(new OnlineCast());
    }
}