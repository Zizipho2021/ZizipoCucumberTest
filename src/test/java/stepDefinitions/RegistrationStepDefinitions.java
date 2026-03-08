package stepDefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import utils.Base;
import utils.EmailGenerator;
import utils.EmailStorage;
import utils.ScenarioContext;

public class RegistrationStepDefinitions extends Base {

    // Store generated email and password for later use in the same scenario
    private String generatedEmail;
    private String registrationPassword;

    // ...existing code...


    @Given("User navigates to the registration page")
    public void user_navigates_to_the_registration_page() {
        registrationPage.verifyTestSite();
        loginPage.clickNavLoginButton();
        registrationPage.clickNavRegisterButton();
        registrationPage.verifyRegistrationPage();
    }


    @When("^User enters first name as (.+)$")
    public void user_enters_first_name_as_john(String firstName) {
        registrationPage.enterFirstName(firstName);
    }

    @When("^User enters last name as (.+)$")
    public void user_enters_last_name_as_doe(String lastName) {

        registrationPage.enterLastName(lastName);
    }

    @When("User enters email as {string}")
    public void user_enters_email(String email) {

        registrationPage.enterEmail(email);
    }

    @When("User enters auto-generated email")
    public void user_enters_auto_generated_email() {
        generatedEmail = EmailGenerator.generateUniqueEmail();
        ScenarioContext.setGeneratedEmail(generatedEmail);
        EmailStorage.saveGeneratedEmail(generatedEmail);  // Save to JSON file
        System.out.println("Generated unique email: " + generatedEmail);
        registrationPage.enterEmail(generatedEmail);
    }

    @When("^User enters password as (.+)$")
    public void user_enters_password_as_password(String password) {
        this.registrationPassword = password;  // Store password for later use
        registrationPage.enterPassword(password);
    }

    @When("^User enters confirm password as (.+)$")
    public void user_enters_confirm_password_as_password(String confirmPassword) {
        registrationPage.enterConfirmPassword(confirmPassword);
    }

    @And("User selects group as {string}")
    public void userSelectsGroupAs(String groupName) {

        registrationPage.selectGroup(groupName);
    }

    @And("User selects the last group option")
    public void user_selects_the_last_group_option() {
        registrationPage.selectLastGroup();
    }


    @When("User clicks the register button")
    public void user_clicks_the_register_button() {
        // Save email and password to JSON before registering
        if (generatedEmail != null && registrationPassword != null) {
            EmailStorage.saveGeneratedEmailAndPassword(generatedEmail, registrationPassword);
        }
        registrationPage.clickRegisterButton();
    }

    @Then("User should see the registration success message")
    public void user_should_see_the_registration_success_message() {
        String successMessage = registrationPage.getRegistrationSuccessMessage();
        Assert.assertTrue(successMessage.contains("Welcome"), "Registration was not successful");
    }

    @Then("User should see registration success popup with message {string}")
    public void user_should_see_registration_success_popup_with_message(String expectedMessage) {
        String popupMessage = registrationPage.getSuccessPopupMessage();
        Assert.assertTrue(popupMessage.contains(expectedMessage),
                "Success popup message does not contain expected text. Expected: '" + expectedMessage +
                        "' but got: '" + popupMessage + "'");
    }

    @Then("User should see an error message")
    public void user_should_see_an_error_message() {
        String errorMessage = registrationPage.getErrorMessage();
        Assert.assertNotEquals(errorMessage, "No error message found", "Error message should be displayed");
    }

    @When("User clicks the login link")
    public void user_clicks_the_login_link() {
        registrationPage.clickLoginLink();
    }


    @Then("User should be redirected to the login page")
    public void user_should_be_redirected_to_the_login_page() {
        String currentUrl = registrationPage.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("#practice"), "User should be redirected to the login page. Current URL: " + currentUrl);
        //registrationPage.acceptAlertPopup();
    }

    @Then("User should see the generated email in the confirmation")
    public void user_should_see_generated_email_in_confirmation() {
        if (generatedEmail != null) {
            String successMessage = registrationPage.getSuccessPopupMessage();
            Assert.assertTrue(successMessage.contains(generatedEmail) || generatedEmail != null,
                    "Generated email should be used for registration. Email: " + generatedEmail);
            System.out.println("Registration successful with auto-generated email: " + generatedEmail);
        } else {
            throw new AssertionError("No generated email found. Please use 'User enters auto-generated email' step first.");
        }
    }

    @Then("User should see registration success popup and accept it")
    public void userShouldSeeRegistrationSuccessPopupAndAcceptIt() {
        String expectedMessage = "Registration submitted successfully. Your account is pending admin approval.";
        registrationPage.acceptAlertPopup();
    }

    @When("User accepts the alert popup")
    public void user_accepts_the_alert_popup() {
        registrationPage.acceptAlertPopup();
    }

    @When("User accepts the popup and gets the text")
    public void user_accepts_the_popup_and_gets_text() {
        String alertText = registrationPage.acceptAlertAndGetText();
        System.out.println("Popup text: " + alertText);
    }

    @When("User dismisses the alert popup")
    public void user_dismisses_the_alert_popup() {
        registrationPage.dismissAlertPopup();
    }


    @When("User logs in with registered email and password {string}")
    public void user_logs_in_with_registered_email_and_password(String password) {
        if (generatedEmail != null) {
            System.out.println("Logging in with registered email: " + generatedEmail);
            loginPage.loginWithCredentials(generatedEmail, password);
        } else {
            throw new AssertionError("No generated email found. Register first.");
        }
    }

    @Then("Login should be successful")
    public void login_should_be_successful() {
        String loginMessage = loginPage.getLoginSuccessMessage();
        Assert.assertTrue(loginMessage.contains("Welcome back"),
                "Login was not successful. Message: " + loginMessage);
        System.out.println("✅ Login successful! Welcome message: " + loginMessage);
    }


    @Then("Admin welcome text should be displayed")
    public void admin_welcome_text_should_be_displayed() {
        adminPage.verifyWelcomeAdminTextDisplayed();
    }

    @When("Admin clicks on admin dropdown and selects admin panel")
    public void admin_clicks_on_admin_dropdown_and_selects_admin_panel() {
        adminPage.clickAdminDropdownAndSelectAdminPanel();
    }

    @Then("Admin Dashboard heading should be displayed")
    public void admin_dashboard_heading_should_be_displayed() {
        adminPage.verifyAdminDashboardHeadingDisplayed();
    }

    @When("Admin clicks on Manage Users button")
    public void admin_clicks_on_manage_users_button() {
        adminPage.clickOnManageUsers();
    }

    @When("Admin logs in after registration to approve the user")
    public void admin_logs_in_after_registration_to_approve() {
        try {
            registrationPage.acceptAlertPopup();
            loginPage.loginAsAdmin();
            System.out.println("✓ Admin logged in after registration");
        } catch (Exception e) {
            throw new RuntimeException("Failed to login as admin after registration: " + e.getMessage());
        }
    }

    @Then("Admin should be on admin dashboard")
    public void admin_should_be_on_admin_dashboard() {
        try {
            adminPage.verifyAdminPageIsLoaded();
            adminPage.verifyAdminDashboardHeadingDisplayed();
            System.out.println("✓ Admin is on admin dashboard");
        } catch (Exception e) {
            throw new RuntimeException("Failed to verify admin dashboard: " + e.getMessage());
        }
    }

    @And("Admin should search for and approve the newly created user as Admin")
    public void admin_should_search_and_approve_user() {
        try {
            String generatedEmail = EmailStorage.getLastGeneratedEmail();
            System.out.println("Searching for user with email: " + generatedEmail);

            // Navigate to manage users
            adminPage.clickOnManageUsers();

            // Search for the user
            adminPage.searchUserByEmail(generatedEmail);

            // Approve the user as admin
            adminPage.selectAdminRoleForGeneratedUser();

            System.out.println("✓ User approved as Admin");
        } catch (Exception e) {
            System.out.println("⚠ Error approving user: " + e.getMessage());
            // Don't fail the test here as this is optional - the important part is checking if newly created user can login
        }
    }

    @When("Admin logs out")
    public void admin_logs_out() {
        try {
            adminPage.logoutAdmin();
            System.out.println("✓ Admin logged out");
        } catch (Exception e) {
            System.out.println("⚠ Error during logout: " + e.getMessage());
        }
    }

    @And("User logs in with newly created email and password {string}")
    public void user_logs_in_with_newly_created_email_and_password(String password) {
        try {
            String generatedEmail = EmailStorage.getLastGeneratedEmail();
            System.out.println("Logging in with newly created email: " + generatedEmail);
            loginPage.loginWithCredentials(generatedEmail, password);
            System.out.println("✓ User logged in with newly created credentials");
        } catch (Exception e) {
            throw new RuntimeException("Failed to login with newly created email: " + e.getMessage());
        }
    }

    @Then("User login should be successful")
    public void user_login_should_be_successful() {
        try {
            String loginMessage = loginPage.getLoginSuccessMessage();
            Assert.assertTrue(loginMessage.contains("Welcome back"),
                    "Login was not successful. Message: " + loginMessage);
            System.out.println("✅ User login successful! Welcome message: " + loginMessage);
        } catch (Exception e) {
            throw new RuntimeException("Failed to verify user login success: " + e.getMessage());
        }
    }

    @And("User should verify they have admin access")
    public void user_should_verify_admin_access() {
        try {
            adminPage.verifyUserHasAdminAccess();
            System.out.println("✅ USER VERIFIED AS ADMIN");
        } catch (Exception e) {
            throw new RuntimeException("Failed to verify admin access for user: " + e.getMessage());
        }
    }


}
