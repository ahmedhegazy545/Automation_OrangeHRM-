package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

// Admin > User Management > Users
public class UsersPage extends BasePage {

    private static final By USERNAME_FILTER = By.xpath(
            "//div[contains(@class,'oxd-input-group')][.//label[normalize-space()='Username']]//input");
    private static final By SEARCH_BUTTON = By.cssSelector("button[type='submit']");
    private static final By ADD_BUTTON = By.xpath("//button[normalize-space()='Add']");
    private static final By LOADER = By.cssSelector(".oxd-loading-spinner");
    // Column 1 is the checkbox, column 2 is the username
    private static final By USERNAME_CELLS = By.cssSelector(
            ".oxd-table-body .oxd-table-row .oxd-table-cell:nth-child(2)");
    private static final By NO_RECORDS = By.xpath("//span[normalize-space()='No Records Found']");
    private static final By FORM_TITLE = By.cssSelector(".orangehrm-main-title");

    public UsersPage(WebDriver driver) {
        super(driver);
    }

    public void searchByUsername(String username) {
        waitForTable();
        type(USERNAME_FILTER, username);
        click(SEARCH_BUTTON);
    }

    // Waits until the filtered table has replaced the full one
    public boolean showsOnly(String username) {
        return wait.until(d -> {
            List<String> names = d.findElements(USERNAME_CELLS).stream().map(WebElement::getText).toList();
            return !names.isEmpty() && names.stream().allMatch(username::equals);
        });
    }

    public boolean showsNoRecords() {
        return visible(NO_RECORDS).isDisplayed();
    }

    public void clickAdd() {
        waitForTable();
        click(ADD_BUTTON);
        wait.until(ExpectedConditions.urlContains("/admin/saveSystemUser"));
    }

    public String formTitle() {
        return textOf(FORM_TITLE);
    }

    private void waitForTable() {
        visible(USERNAME_CELLS);
        wait.until(ExpectedConditions.invisibilityOfElementLocated(LOADER));
    }
}
