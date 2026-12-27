package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class LoginPage extends BasePage {

    private static final By USERNAME = By.name("username");
    private static final By PASSWORD = By.name("password");
    private static final By LOGIN_BUTTON = By.cssSelector("button[type='submit']");
    private static final By ALERT = By.cssSelector(".oxd-alert-content-text");
    // Labels of the fields that show a "Required" message
    private static final By REQUIRED_FIELD_LABELS = By.xpath(
            "//div[contains(@class,'oxd-input-group')]"
                    + "[.//span[contains(@class,'oxd-input-field-error-message') and normalize-space()='Required']]"
                    + "//label");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public LoginPage open() {
        open("/auth/login");
        return this;
    }

    public DashboardPage loginAs(String username, String password) {
        type(USERNAME, username);
        type(PASSWORD, password);
        click(LOGIN_BUTTON);
        return new DashboardPage(driver);
    }

    public boolean isDisplayed() {
        return visible(LOGIN_BUTTON).isDisplayed();
    }

    public String alertMessage() {
        return textOf(ALERT);
    }

    public List<String> requiredFields() {
        visible(REQUIRED_FIELD_LABELS);
        return driver.findElements(REQUIRED_FIELD_LABELS).stream().map(WebElement::getText).toList();
    }
}
