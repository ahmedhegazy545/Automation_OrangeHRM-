package tests;

import config.Config;
import org.testng.annotations.Test;
import pages.UsersPage;

import static org.testng.Assert.assertEquals;

public class AdminTestCase extends BaseTest {

    @Test
    public void openAddUserForm() {
        UsersPage users = loginPage.loginAs(Config.adminUsername(), Config.adminPassword()).openAdmin();
        users.clickAdd();
        assertEquals(users.formTitle(), "Add User");
        assertEquals(driver.getCurrentUrl(), Config.baseUrl() + "/admin/saveSystemUser");
    }
}
