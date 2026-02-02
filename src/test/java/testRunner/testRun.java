package testRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources/Features/actions.feature",
        glue = "stepDefinitions",
        plugin = { "pretty", "html:target/cucumber-report.html" },
        monochrome = true,
        dryRun = false
)
public class testRun extends AbstractTestNGCucumberTests {
}
