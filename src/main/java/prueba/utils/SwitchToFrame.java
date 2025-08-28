package prueba.utils;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import org.openqa.selenium.WebDriver;
public class SwitchToFrame implements Task {
    private final String frameName;
    public SwitchToFrame(String frameName) {
        this.frameName = frameName;
    }
    public static SwitchToFrame byNameOrId(String frameName) {
        return Tasks.instrumented(SwitchToFrame.class, frameName);
    }
    @Override
    public <T extends Actor> void performAs(T actor) {
        WebDriver driver = BrowseTheWeb.as(actor).getDriver();
        driver.switchTo().frame(frameName);
    }
}