package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.ITestContext;
import org.testng.annotations.DataProvider;

// Re-runs ONLY the scenarios that failed in the last TestRunner run.
// The "@" means: read the list of scenarios from this file
// (TestRunner's rerun plugin writes it).
@CucumberOptions(
        features = "@target/failed_scenarios.txt",
        glue = {"stepdefinitions", "hooks"},
        plugin = {
                "pretty",
                "html:target/cucumber-report-rerun.html"
        }
)
public class FailedRunner extends AbstractTestNGCucumberTests {

    @Override
    @DataProvider(parallel = true)
    public Object[][] scenarios(ITestContext context) {
        return super.scenarios(context);
    }
}
