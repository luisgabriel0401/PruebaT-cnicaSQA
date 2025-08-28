package prueba.task;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Switch;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.waits.WaitUntil;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

import static prueba.userInterfaces.DateUi.*;

public class DateTask implements Task {

    private final int day;
    private final int monthsAhead;

    private DateTask(int day, int monthsAhead) {
        this.day = day;
        this.monthsAhead = monthsAhead;
    }

    public static Performable of(int day, int monthsAhead) {
        return new DateTask(day, monthsAhead);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(
                Switch.toFrame(0),
                WaitUntil.the(INPUT_DATE, WebElementStateMatchers.isClickable()).forNoMoreThan(10).seconds(),
                Click.on(INPUT_DATE),
                WaitUntil.the(POPUP_DATEPICKER, WebElementStateMatchers.isVisible()).forNoMoreThan(10).seconds()
        );

        LocalDate target = LocalDate.now().plusMonths(monthsAhead);
        String expectedHeader = target.format(DateTimeFormatter.ofPattern("MMMM yyyy", Locale.ENGLISH));
        String header = actor.asksFor(Text.of(TITLE));

        while (!header.equalsIgnoreCase(expectedHeader)) {
            actor.attemptsTo(
                    WaitUntil.the(BTN_NEXT, WebElementStateMatchers.isClickable()).forNoMoreThan(10).seconds(),
                    Click.on(BTN_NEXT),
                    WaitUntil.the(TITLE, WebElementStateMatchers.isVisible()).forNoMoreThan(10).seconds()
            );
            header = actor.asksFor(Text.of(TITLE));
        }

        actor.attemptsTo(
                WaitUntil.the(DAY.of(String.valueOf(day)), WebElementStateMatchers.isClickable()).forNoMoreThan(10).seconds(),
                Click.on(DAY.of(String.valueOf(day))),
                Switch.toDefaultContext()
        );
    }
}
