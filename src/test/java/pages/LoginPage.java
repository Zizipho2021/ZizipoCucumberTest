package pages;

import elements.LoginElements;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {

    WebDriver driver;
    LoginElements loginElements;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.loginElements = PageFactory.initElements(driver, LoginElements.class);
    }

    public void clickNavLoginButton() {
        new WebDriverWait(driver, Duration.ofSeconds(20)).until(ExpectedConditions.elementToBeClickable(loginElements.navLoginButton));
        loginElements.navLoginButton.click();
    }

    private void ensureLoginFormVisible() {
        new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.visibilityOf(loginElements.usernameField));
        loginElements.usernameField.isDisplayed();
    }

    public void enterUsername(String username) {
        ensureLoginFormVisible();
        loginElements.usernameField.clear();
        loginElements.usernameField.sendKeys(username);
    }

    public void enterPassword(String password) {
        ensureLoginFormVisible();
        loginElements.passwordField.clear();
        loginElements.passwordField.sendKeys(password);
    }

    public void clickLoginButton() {
        loginElements.loginButton.click();
    }

    public String getLoginSuccessMessage() {
        new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.visibilityOf(loginElements.verifyLoginIsSuccessful));
        return loginElements.verifyLoginIsSuccessful.getText();
    }

    /**
     * Navigate to the login page by clicking the nav login button
     */
    public void navigateToLoginPage() {
        try {
            // First check if we're already on the login page
            if (loginElements.usernameField.isDisplayed()) {
                System.out.println("Already on login page");
                return;
            }
        } catch (Exception e) {
            // Not on login page, need to navigate
            System.out.println("Navigating to login page...");
        }

        // Click the nav login button to show the login form
        try {
            clickNavLoginButton();
            System.out.println("✓ Clicked nav login button");
        } catch (Exception e) {
            System.out.println("⚠ Could not click nav login button, login form may already be visible: " + e.getMessage());
        }
    }

    public void verifyLoginPage() {
        navigateToLoginPage();
        ensureLoginFormVisible();
    }

    /**
     * Login with admin credentials (default)
     */
    public void loginAsAdmin() {

        loginAsAdminWithCredentials("admin@gmail.com", "@12345678");
    }

    /**
     * Login with custom admin credentials
     */
    public void loginAsAdminWithCredentials(String email, String password) {
        ensureLoginFormVisible();
        clearLoginFields();
        enterUsername(email);
        enterPassword(password);
        clickLoginButton();
        System.out.println("Admin login completed");
    }

    /**
     * Login with any credentials
     */
    public void loginWithCredentials(String email, String password) {
        System.out.println("Logging in with email: " + email);
        ensureLoginFormVisible();
        enterUsername(email);
        enterPassword(password);
        clickLoginButton();
    }

    public void clearLoginFields() {
        ensureLoginFormVisible();
        loginElements.usernameField.clear();
        loginElements.passwordField.clear();
    }

}
