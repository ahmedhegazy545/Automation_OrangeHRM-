package stepdefinitions;

import hooks.Hooks;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.DashboardPage;
import pages.UsersPage;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class UserManagementSteps {

    private UsersPage usersPage;

    @Given("I am on the user management page")
    public void iAmOnTheUserManagementPage() {
        usersPage = new DashboardPage(Hooks.getDriver()).openAdmin();
    }

    @When("I search for the username {string}")
    public void iSearchForTheUsername(String username) {
        usersPage.searchByUsername(username);
    }

    @When("I choose to add a user")
    public void iChooseToAddAUser() {
        usersPage.clickAdd();
    }

    @Then("only the user {string} is listed")
    public void onlyTheUserIsListed(String username) {
        assertTrue(usersPage.showsOnly(username));
    }

    @Then("no records are found")
    public void noRecordsAreFound() {
        assertTrue(usersPage.showsNoRecords());
    }

    @Then("the {string} form is displayed")
    public void theFormIsDisplayed(String title) {
        assertEquals(usersPage.formTitle(), title);
    }
}
