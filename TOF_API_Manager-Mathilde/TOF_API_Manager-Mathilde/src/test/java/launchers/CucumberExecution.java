package launchers;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = CucumberExecution.FEATURES_PATH,
        tags = "@Firefox",
        plugin = {
                CucumberExecution.PRETTY_PLUGIN,
                CucumberExecution.HTML_PLUGIN,
                CucumberExecution.JSON_PLUGIN,
                CucumberExecution.JUNIT_PLUGIN
        },
        glue = {"step_definitions", "cucumber_setup", "PageObjectModel"}
)
public class CucumberExecution {

    // Extracted constants for better maintainability
    public static final String FEATURES_PATH = "src/test/resources/features";
    public static final String PRETTY_PLUGIN = "pretty";
    public static final String HTML_PLUGIN = "html:target/cucumber";
    public static final String JSON_PLUGIN = "json:target/cucumber.json";
    public static final String JUNIT_PLUGIN = "junit:target/cucumber.xml";
}