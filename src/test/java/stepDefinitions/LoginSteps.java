package stepDefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import utils.Base;
import utils.ScenarioContext;

public class LoginSteps extends Base {

    @Given("I am on the login page")
    public void i_am_on_the_login_page() {
        loginPage.verifyLoginPage();
    }

    @When("I enter valid username {}")
    public void i_enter_valid_username(String username) {

        loginPage.enterUsername(username);
    }

    @And("I enter valid password {}")
    public void i_enter_valid_password(String password) {

        loginPage.enterPassword(password);
    }

    @And("I click the login button")
    public void i_click_the_login_button() {
        loginPage.clickLoginButton();
        //  Thread.sleep(2000); // Add a short sleep to allow time for the login process to complete
    }

    @Then("I should be redirected to the dashboard")
    public void i_should_be_redirected_to_the_dashboard() {
        String actualValue = loginPage.getLoginSuccessMessage();
        System.out.println("Actual login success message: " + actualValue);
        String expectedValue = "Welcome back, Admin! \uD83D\uDC4B";
        Assert.assertEquals(actualValue, expectedValue, "Expected message: " + expectedValue + ", but got: " + actualValue);
    }


    @When("User the user logins with the newly registered email and password")
    public void userTheUserLoginsWithTheNewlyRegisteredEmailAndPassword() {
        String email = ScenarioContext.getGeneratedEmail();
        String password = "Password@123";
        Assert.assertNotNull(email, "No generated email found in context. Please register a user first.");
        System.out.println("Logging in with registered email from context: " + email);

        loginPage.loginAsAdminWithCredentials(email, password);
    }

    @Then("verify that the user is logged in successfully admin welcome text should be displayed")
    public void verifyThatTheUserIsLoggedInSuccessfullyAdminWelcomeTextShouldBeDisplayed() {
        adminPage.verifyAdminDashboardHeadingDisplayed();


    }

    @When("Admin logs in after registration with admin <username> and <password>")
    public void adminLogsInAfterRegistrationWithAdminUsernameAndPassword(String username, String password) {
        loginPage.loginAsAdminWithCredentials(username, password);
    }

    @Given("Admin logs in after registration with {}")
    public void adminLogsInAfterRegistrationWithPassword(String password) {
        String email = ScenarioContext.getGeneratedEmail();

        adminPage.newUserdetails(email, password);

    }
}
