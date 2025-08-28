package prueba.stepDefinitions;

import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import io.github.bonigarcia.wdm.WebDriverManager;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.setTheStage;
import static net.serenitybdd.screenplay.actors.OnStage.theActorCalled;
import static org.hamcrest.Matchers.is;

import prueba.task.DateTask;
import prueba.questions.HomeQuestions;

public class DateStepDef {

    @Before
    public void setStage() {
        setTheStage(new OnlineCast());
    }

    @Given("que el usuario se encuentra en la pagina de JQuery Datepicker {string}")
    public void abrirPagina(String url) {
        WebDriverManager.chromedriver().setup();
        theActorCalled("Test").wasAbleTo(Open.url(url));
    }

    @When("selecciona la fecha 15 del mes actual en el campo Date")
    public void seleccionar15MesActual() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                DateTask.of(15, 0)
        );
    }

    @Then("se visualizará la fecha en el campo")
    public void validar15MesActual() {
        OnStage.theActorInTheSpotlight().should(
                seeThat(HomeQuestions.fechaSeleccionadaEs(15, 0), is(true))
        );
    }

    @When("selecciona la fecha 10 del siguiente mes en el campo Date")
    public void seleccionar10SiguienteMes() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                DateTask.of(10, 1)
        );
    }

    @Then("se visualizará la fecha del día 10 del siguiente mes en el campo")
    public void validar10SiguienteMes() {
        OnStage.theActorInTheSpotlight().should(
                seeThat(HomeQuestions.fechaSeleccionadaEs(10, 1), is(true))
        );
    }
}
