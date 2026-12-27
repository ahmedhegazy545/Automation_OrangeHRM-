package hooks;

import driver.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

// Runs before and after every scenario: opens and closes the browser.
public class Hooks {

    // ThreadLocal: each thread (each scenario) gets its OWN browser,
    // so parallel scenarios never share or close each other's browser.
    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();

    @Before
    public void setUp() {
        DRIVER.set(DriverFactory.create());
    }

    // Runs after every step, but only takes a screenshot when that step failed.
    @AfterStep
    public void screenshotOnFailedStep(Scenario scenario) {
        WebDriver driver = DRIVER.get();
        if (driver != null && scenario.isFailed()) {
            byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            scenario.attach(screenshot, "image/png", scenario.getName());
        }
    }

    @After
    public void tearDown() {
        WebDriver driver = DRIVER.get();
        if (driver != null) {
            driver.quit();
            DRIVER.remove();
        }
    }

    // Step definitions call this to get the browser of the current scenario.
    public static WebDriver getDriver() {
        return DRIVER.get();
    }
}
