package prueba.userInterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class DateUi {

    public static final Target INPUT_DATE = Target.the("campo Date")
            .located(By.id("datepicker"));

    public static final Target POPUP_DATEPICKER = Target.the("popup del datepicker")
            .located(By.id("ui-datepicker-div"));

    public static final Target BTN_NEXT = Target.the("botón Next")
            .located(By.cssSelector(".ui-datepicker-next"));

    public static final Target DAY = Target.the("día {0}")
            .locatedBy("//table[contains(@class,'ui-datepicker-calendar')]//a[normalize-space()='{0}']");

    public static final Target TITLE = Target.the("título Mes Año")
            .located(By.cssSelector(".ui-datepicker-title"));
}
