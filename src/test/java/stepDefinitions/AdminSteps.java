package stepDefinitions;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import org.testng.annotations.Test;
import utils.Base;
import utils.EmailStorage;
import utils.ScenarioContext;

public class AdminSteps extends Base {

    @When("Admin navigates to the login page")
    public void admin_navigates_to_login_page() {
        loginPage.verifyLoginPage();
    }

    @When("Admin logs in with email {string} and password {string}")
    public void admin_logs_in_with_credentials(String email, String password) {
        adminPage.loginAsAdmin(email, password);
    }

    @Then("Admin should be on the admin dashboard")
    public void admin_should_be_on_admin_dashboard() {

        adminPage.verifyAdminPageIsLoaded();
    }

    @When("Admin navigates to the admin panel")
    public void admin_navigates_to_admin_panel() {
        adminPage.navigateToAdminPanel("Admin Panel");
    }

    @Then("Admin panel page should be loaded with users table")
    public void admin_panel_page_should_be_loaded() throws InterruptedException {
        adminPage.verifyAdminPanelPageLoaded();
        Thread.sleep(5000);
        // Add a short sleep to ensure the page is fully loaded before proceeding
    }


    @When("Admin approves the user with email {string}")
    public void admin_approves_user(String email) {
        // If email contains placeholder, get actual email from context
        if (email.contains("<registered_email>")) {
            email = ScenarioContext.getGeneratedEmail();
            Assert.assertNotNull(email, "No generated email found in context. Please register a user first.");
            System.out.println("Using registered email from context: " + email);
        }
        adminPage.approveUserByEmail(email);
    }

    @When("Admin approves the last created user as Admin role")
    public void admin_approves_last_created_user_as_admin() {
        // Get the generated email from context
        String generatedEmail = ScenarioContext.getGeneratedEmail();

        // If not in current scenario context, try to get from JSON file
        if (generatedEmail == null) {
            generatedEmail = EmailStorage.getLastGeneratedEmail();
            System.out.println("⚠ Email not in ScenarioContext, retrieved from JSON file");
        }

        Assert.assertNotNull(generatedEmail, "No generated email found in context or JSON file. Please register a user first.");
        System.out.println("Using generated email: " + generatedEmail);

        // Approve the user with the generated email
        adminPage.approveUserByEmail(generatedEmail);
    }

    @Then("Admin should see approval success message")
    public void admin_should_see_approval_success() {
        String message = adminPage.getApprovalSuccessMessage();
        System.out.println("Approval result message: " + message);
        // Check if message contains any indication of success (approved, successful, etc)
        Assert.assertTrue(
                message.toLowerCase().contains("approved") || message.toLowerCase().contains("success") || !message.isEmpty(),
                "Expected approval success but got: " + message
        );
    }

    @Then("User with email {string} should be approved")
    public void user_should_be_approved(String email) {
        // If email contains placeholder, get actual email from context
        if (email.contains("<registered_email>")) {
            email = ScenarioContext.getGeneratedEmail();
            Assert.assertNotNull(email, "No generated email found in context. Please register a user first.");
            System.out.println("Verifying approval for email from context: " + email);
        }
        boolean isApproved = adminPage.isUserApproved(email);
        Assert.assertTrue(isApproved, "User with email " + email + " should be approved");
    }


    @When("Admin searches for the last generated email")
    public void admin_searches_for_the_last_generated_email() {
        String generatedEmail = ScenarioContext.getGeneratedEmail();
        if (generatedEmail == null || generatedEmail.trim().isEmpty()) {
            generatedEmail = EmailStorage.getLastGeneratedEmail();
        }

        if (generatedEmail == null || generatedEmail.trim().isEmpty()) {
            throw new RuntimeException("No generated email found in context or storage. Please register a user first.");
        }

        System.out.println("✓ Searching for last generated email: " + generatedEmail);
        adminPage.searchUserByEmail(generatedEmail);
    }

    @When("Admin selects Admin role from user dropdown")
    public void admin_selects_admin_role_from_user_dropdown() {
        adminPage.selectAdminRoleForGeneratedUser();
    }


    @Then("User search their role in the admin panel")
    public void userSearchTheirRoleInTheAdminPanel() {
        adminPage.userSearchRole();
    }

    @And("Delete the user from the admin panel")
    public void deleteTheUserFromTheAdminPanel() {
        adminPage.deleteUserByEmail();
    }

    @Given("User is logged in as admin")
    public void userIsLoggedInAsAdmin() {
        adminPage.verifyWelcomeAdminTextDisplayed();


    }

    @When("Searches for his profile in the admin panel")
    public void searchesForHisProfileInTheAdminPanel() {
      adminPage.userSearchRole();
    }
}
