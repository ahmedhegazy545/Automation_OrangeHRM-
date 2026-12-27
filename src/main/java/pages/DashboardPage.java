package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

// The page shown after login, with the side menu and the user menu.
public class DashboardPage extends BasePage {

    private static final By HEADER = By.cssSelector(".oxd-topbar-header-breadcrumb-module");
    private static final By ADMIN_MENU = By.cssSelector("a[href*='viewAdminModule']");
    private static final By USER_MENU = By.cssSelector(".oxd-userdropdown-tab");
    private static final By LOGOUT = By.cssSelector("a[href*='/auth/logout']");

    public DashboardPage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        open("/dashboard/index");
    }

    public String header() {
        return textOf(HEADER);
    }

    public UsersPage openAdmin() {
        click(ADMIN_MENU);
        return new UsersPage(driver);
    }

    public LoginPage logout() {
        click(USER_MENU);
        click(LOGOUT);
        return new LoginPage(driver);
    }
}
