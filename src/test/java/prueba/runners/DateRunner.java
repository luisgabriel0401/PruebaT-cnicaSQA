package prueba.runners;

import net.serenitybdd.cucumber.CucumberWithSerenity;
import io.cucumber.junit.CucumberOptions;
import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.junit.runner.RunWith;
import org.junit.BeforeClass;
import java.io.IOException;
import prueba.utils.DataToFeature;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features = "src/test/resources/features/date.feature",
        glue = "prueba.stepDefinitions",
        tags = "@Date",
        plugin = {"pretty"},
        snippets = CucumberOptions.SnippetType.CAMELCASE
)
public class DateRunner {
    @BeforeClass
    public static void beforeSuite() throws IOException, InvalidFormatException {
        DataToFeature.overrideFeatureFiles("src/test/resources/features/date.feature");
    }
}
