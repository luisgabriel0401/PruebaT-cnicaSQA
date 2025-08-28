package prueba.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.actions.Switch;
import net.serenitybdd.screenplay.questions.Attribute;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import static prueba.userInterfaces.DateUi.INPUT_DATE;

public class HomeQuestions {

    public static Question<Boolean> fechaSeleccionadaEs(int day, int monthsAhead) {
        return actor -> {
            actor.attemptsTo(Switch.toDefaultContext(), Switch.toFrame(0));
            String actual = actor.asksFor(Attribute.of(INPUT_DATE).named("value"));
            String esperado = LocalDate.now()
                    .plusMonths(monthsAhead)
                    .withDayOfMonth(day)
                    .format(DateTimeFormatter.ofPattern("MM/dd/yyyy"));
            return esperado.equals(actual);
        };
    }
}
