package runner;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"stepDefinition", "utilities"},
        plugin = {"pretty",
                "html:SeleniumCucumber/ExtendReports.html",
                "html:target/TESTREPORTS.html",
                "json:target/cucumber.json"},
        tags = "@Test1 or @Test2 or @Test3 or @Test4"
)
public class TestRunner {

}