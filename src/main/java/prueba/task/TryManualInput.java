package prueba.task;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.Switch;
import net.serenitybdd.screenplay.waits.WaitUntil;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;

import static prueba.userInterfaces.DateUi.INPUT_DATE;

public class TryManualInput implements Task {

    private final String attempt;

    private TryManualInput(String attempt) {
        this.attempt = attempt;
    }

    public static Performable withText(String attempt) {
        return new TryManualInput(attempt);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Switch.toFrame(0),
                WaitUntil.the(INPUT_DATE, WebElementStateMatchers.isClickable()).forNoMoreThan(10).seconds(),
                Click.on(INPUT_DATE),
                Enter.theValue(attempt).into(INPUT_DATE),
                Switch.toDefaultContext()
        );
    }
}
