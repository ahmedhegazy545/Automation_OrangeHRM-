package tests;

import org.testng.annotations.Test;

import java.util.List;

import static org.testng.Assert.assertEquals;

public class LoginTestCase extends BaseTest {

    @Test
    public void validLogin() {
        assertEquals(loginPage.loginAs("Admin", "admin123").header(), "Dashboard");
    }

    @Test
    public void invalidUsername() {
        loginPage.loginAs("dmin", "admin123");
        assertEquals(loginPage.alertMessage(), "Invalid credentials");
    }

    @Test
    public void invalidPassword() {
        loginPage.loginAs("Admin", "admin111");
        assertEquals(loginPage.alertMessage(), "Invalid credentials");
    }

    @Test
    public void emptyPassword() {
        loginPage.loginAs("Admin", "");
        assertEquals(loginPage.requiredFields(), List.of("Password"));
    }

    @Test
    public void emptyUsername() {
        loginPage.loginAs("", "admin123");
        assertEquals(loginPage.requiredFields(), List.of("Username"));
    }

    @Test
    public void emptyUsernameAndPassword() {
        loginPage.loginAs("", "");
        assertEquals(loginPage.requiredFields(), List.of("Username", "Password"));
    }
}
