package co.com.sqa.retotecnico.runners;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features = "src/test/resources/features",
        glue = "co.com.sqa.retotecnico.stepdefinitions",
        snippets = CucumberOptions.SnippetType.CAMELCASE
)
public class DatepickerRunner {

}