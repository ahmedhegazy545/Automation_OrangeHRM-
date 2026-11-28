package hooks;

import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

// Runs before and after every scenario: opens and closes the browser.
public class Hooks {

    // ThreadLocal: each thread (each scenario) gets its OWN browser,
    // so parallel scenarios never share or close each other's browser.c
    private static final ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    @Before
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        // On GitHub Actions (CI=true) there is no screen, so run Chrome headless.
        if ("true".equals(System.getenv("CI"))) {
            options.addArguments("--headless=new", "--no-sandbox",
                    "--disable-dev-shm-usage", "--window-size=1920,1080");
        }
        WebDriver d = new ChromeDriver(options);
        d.manage().window().maximize();
        driver.set(d);
    }

    // Runs after EVERY step, but only takes a screenshot when that step failed,
    // so passing steps cost nothing. The screenshot is attached to the failed step.
    @AfterStep
    public void screenshotOnFailedStep(Scenario scenario) {
        WebDriver d = driver.get();
        if (d != null && scenario.isFailed()) {
            byte[] screenshot = ((TakesScreenshot) d).getScreenshotAs(OutputType.BYTES);
            scenario.attach(screenshot, "image/png", scenario.getName());
        }
    }

    @After
    public void tearDown() {
        WebDriver d = driver.get();
        if (d != null) {
            d.quit();
            driver.remove();
        }
    }

    // Step definitions call this to get the browser of the current scenario.
    public static WebDriver getDriver() {
        return driver.get();
    }
}
