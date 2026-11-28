package stepdefinitions;

import Pages.DashBoardPage;
import Pages.LoginPage;
import hooks.Hooks;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;

import static org.testng.Assert.assertTrue;

public class LoginSteps {

    private LoginPage loginPage;
    private DashBoardPage dashBoard;

    @Given("I am on the login page")
    public void iAmOnTheLoginPage() {
        WebDriver driver = Hooks.getDriver();
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        loginPage = new LoginPage(driver);
    }

    @When("I enter valid username {string} and password {string}")
    public void iEnterValidUsernameAndPassword(String username, String password) {
        loginPage.addUsername(username);
        loginPage.addPassword(password);
    }

    @When("I click the login button")
    public void iClickTheLoginButton() {
        dashBoard = loginPage.ClickButton();
    }

    @Then("I should be redirected to the dashboard page {string}")
    public void iShouldBeRedirectedToTheDashboardPage(String message) {
        assertTrue(dashBoard.DashBoardTextIsDisplayed(), message);
    }

    @When("I enter valid username {string} and Invalid password {string}")
    public void iEnterValidUsernameAndInvalidPassword(String username, String password) {
        loginPage.addUsername(username);
        loginPage.addPassword(password);
    }

    @Then("I should be displayed error message {string}")
    public void iShouldBeDisplayedErrorMessage(String message) {
        assertTrue(loginPage.InvalidErrorPassword(), message);
    }
}
