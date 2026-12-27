package stepdefinitions;

import config.Config;
import hooks.Hooks;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.DashboardPage;
import pages.LoginPage;

import java.util.List;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class LoginSteps {

    private final LoginPage loginPage = new LoginPage(Hooks.getDriver());
    private final DashboardPage dashboardPage = new DashboardPage(Hooks.getDriver());

    @Given("I am on the login page")
    public void iAmOnTheLoginPage() {
        loginPage.open();
    }

    @Given("I am logged in as an administrator")
    public void iAmLoggedInAsAnAdministrator() {
        loginPage.open().loginAs(Config.adminUsername(), Config.adminPassword());
        assertEquals(dashboardPage.header(), "Dashboard");
    }

    @When("I log in with username {string} and password {string}")
    public void iLogInWith(String username, String password) {
        loginPage.loginAs(username, password);
    }

    @When("I log out")
    public void iLogOut() {
        dashboardPage.logout();
    }

    @When("I open the dashboard without logging in")
    public void iOpenTheDashboardWithoutLoggingIn() {
        dashboardPage.open();
    }

    @Then("the {string} page is displayed")
    public void thePageIsDisplayed(String header) {
        assertEquals(dashboardPage.header(), header);
    }

    @Then("the login page is displayed")
    public void theLoginPageIsDisplayed() {
        assertTrue(loginPage.isDisplayed());
    }

    @Then("I see the login error {string}")
    public void iSeeTheLoginError(String message) {
        assertEquals(loginPage.alertMessage(), message);
    }

    // Accepts one field or a comma-separated list: "Username, Password"
    @Then("these fields are marked as required: {string}")
    public void theseFieldsAreMarkedAsRequired(String fields) {
        assertEquals(loginPage.requiredFields(), List.of(fields.split(",\\s*")));
    }
}
