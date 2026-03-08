package pages;

import elements.RegistrationElements;
import org.openqa.selenium.Alert;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class RegistrationPage {

    WebDriver driver;
    RegistrationElements registrationElements;

    public RegistrationPage(WebDriver driver) {
        this.driver = driver;
        this.registrationElements = PageFactory.initElements(driver, RegistrationElements.class);
    }

    public void verifyTestSite() {
        new WebDriverWait(driver, Duration.ofSeconds(500)).until(ExpectedConditions.visibilityOf(registrationElements.heroYearText));

    }

    public void clickNavRegisterButton() {
        new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.visibilityOf(registrationElements.navRegisterButton));
        registrationElements.navRegisterButton.click();
    }

    public void verifyRegistrationPage() {

        // Wait for the registration form to be visible
        new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.visibilityOf(registrationElements.verifyAccountText));
    }

    public void enterFirstName(String firstName) {

        registrationElements.firstNameField.sendKeys(firstName);

    }

    public void enterLastName(String lastName) {
        registrationElements.lastNameField.sendKeys(lastName);
    }

    public void enterEmail(String email) {
        registrationElements.emailField.sendKeys(email);
    }

    public void enterPassword(String password) {
        registrationElements.passwordField.sendKeys(password);
    }

    public void enterConfirmPassword(String confirmPassword) {
        registrationElements.confirmPasswordField.sendKeys(confirmPassword);
    }

    public void selectLastGroup() {
        try {
            System.out.println("Attempting to select LAST group option from dropdown");

            new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.visibilityOf(registrationElements.groupDropdown));

            boolean isEnabled = registrationElements.groupDropdown.isEnabled();
            System.out.println("Group dropdown enabled status: " + isEnabled);

            if (!isEnabled) {
                System.out.println("Dropdown is disabled, waiting for it to be enabled...");
                try {
                    Thread.sleep(2000);
                    isEnabled = registrationElements.groupDropdown.isEnabled();
                    System.out.println("Dropdown enabled after wait: " + isEnabled);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }

            if (!isEnabled) {
                System.out.println("Dropdown still disabled, enabling with JavaScript...");
                ((JavascriptExecutor) driver).executeScript(
                        "arguments[0].removeAttribute('disabled')",
                        registrationElements.groupDropdown
                );
            }

            Select select = new Select(registrationElements.groupDropdown);
            java.util.List<org.openqa.selenium.WebElement> options = select.getOptions();

            System.out.println("Available group options:");
            for (int i = 0; i < options.size(); i++) {
                System.out.println("  [" + i + "] '" + options.get(i).getText() + "'");
            }

            // Pick the last non-empty option and skip common placeholder text.
            int targetIndex = -1;
            for (int i = options.size() - 1; i >= 0; i--) {
                String text = options.get(i).getText() == null ? "" : options.get(i).getText().trim();
                if (!text.isEmpty() && !text.toLowerCase().contains("select")) {
                    targetIndex = i;
                    break;
                }
            }

            if (targetIndex < 0) {
                throw new RuntimeException("No valid group options to select");
            }

            String targetText = options.get(targetIndex).getText();
            select.selectByIndex(targetIndex);
            System.out.println("✓ Selected LAST group option: '" + targetText + "' (index: " + targetIndex + ")");
        } catch (Exception e) {
            throw new RuntimeException("Failed to select last group option", e);
        }
    }

    public void selectGroup(String groupName) {
        try {
            System.out.println("Attempting to select group: " + groupName);

            // Wait for dropdown to be visible
            new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.visibilityOf(registrationElements.groupDropdown));

            // Check if dropdown is enabled
            boolean isEnabled = registrationElements.groupDropdown.isEnabled();
            System.out.println("Group dropdown enabled status: " + isEnabled);

            // If disabled, try waiting a bit for it to become enabled
            if (!isEnabled) {
                System.out.println("Dropdown is disabled, waiting for it to be enabled...");
                try {
                    Thread.sleep(2000); // Wait 2 seconds for any JavaScript to enable it
                    isEnabled = registrationElements.groupDropdown.isEnabled();
                    System.out.println("Dropdown enabled after wait: " + isEnabled);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }

            // If still disabled, enable it with JavaScript
            if (!isEnabled) {
                System.out.println("Dropdown still disabled, enabling with JavaScript...");
                ((JavascriptExecutor) driver).executeScript(
                        "arguments[0].removeAttribute('disabled')",
                        registrationElements.groupDropdown
                );
                System.out.println("Dropdown enabled via JavaScript");
            }

            // Click the dropdown to open it
            registrationElements.groupDropdown.click();

            // Select the option
            Select select = new Select(registrationElements.groupDropdown);

            // Log available options
            System.out.println("Available group options:");
            select.getOptions().forEach(option ->
                    System.out.println("  - " + option.getText())
            );

            // Select by visible text
            select.selectByVisibleText(groupName);
            System.out.println("✓ Selected group: " + groupName);

        } catch (Exception e) {
            System.out.println("Error selecting group: " + e.getMessage());
            throw new RuntimeException("Failed to select group: " + groupName, e);
        }
    }

    public void clickRegisterButton() {

        registrationElements.registerButton.click();
    }

    public String getRegistrationSuccessMessage() {
        return registrationElements.verifyRegistrationSuccessful.getText();
    }

    public String getSuccessPopupMessage() {
        try {
            // Add a small delay to let the alert appear
            Thread.sleep(3000);

            // Try to handle JavaScript alert if present
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            try {
                Alert alert = wait.until(ExpectedConditions.alertIsPresent());
                String alertText = alert.getText();
                System.out.println("✅ Alert found with text: " + alertText);
                alert.accept(); // Accept (click OK) the alert
                System.out.println("✅ Alert accepted successfully");
                return alertText;  // Return alert text - don't try to find DOM element
            } catch (org.openqa.selenium.TimeoutException e) {
                System.out.println("⚠️ No JavaScript alert found after 10 seconds. Alert may have auto-dismissed or doesn't exist.");
                System.out.println("⚠️ Trying to find DOM element as fallback...");

                // Only try DOM element if alert truly times out
                try {
                    new WebDriverWait(driver, Duration.ofSeconds(10))
                            .until(ExpectedConditions.visibilityOf(registrationElements.registrationSuccessPopup));
                    String domText = registrationElements.registrationSuccessPopup.getText();
                    System.out.println("✅ DOM element found with text: " + domText);
                    return domText;
                } catch (Exception domException) {
                    System.out.println("❌ DOM element also not found: " + domException.getMessage());
                    throw domException;
                }
            }
        } catch (InterruptedException ie) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Thread interrupted during alert handling", ie);
        } catch (Exception e) {
            System.out.println("❌ Error in getSuccessPopupMessage: " + e.getMessage());
            throw new RuntimeException("Failed to get success popup message: " + e.getMessage(), e);
        }
    }

    public String getErrorMessage() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(5)).until(ExpectedConditions.visibilityOf(registrationElements.errorMessage));
            return registrationElements.errorMessage.getText();
        } catch (Exception e) {
            return "No error message found";
        }
    }

    public void clickLoginLink() {

        registrationElements.loginLink.click();
    }

    /**
     * Accepts/dismisses any JavaScript alert popup
     * Waits for alert to appear and clicks OK
     */
    public void acceptAlertPopup() {
        try {
            // Add small delay to let alert appear
            Thread.sleep(1000);

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            try {
                Alert alert = wait.until(ExpectedConditions.alertIsPresent());
                String alertText = alert.getText();
                System.out.println("✅ Alert popup detected: " + alertText);
                alert.accept();
                System.out.println("✅ Alert popup accepted successfully");
            } catch (org.openqa.selenium.TimeoutException e) {
                System.out.println("⚠️ No alert popup found to accept");
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Thread interrupted while accepting alert", e);
        } catch (Exception e) {
            System.out.println("❌ Error accepting alert popup: " + e.getMessage());
        }
    }

    /**
     * Accepts alert popup and returns its text
     *
     * @return The text content of the alert
     */
    public String acceptAlertAndGetText() {
        try {
            Thread.sleep(1000);

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            Alert alert = wait.until(ExpectedConditions.alertIsPresent());
            String alertText = alert.getText();
            System.out.println("✅ Alert text: " + alertText);
            alert.accept();
            System.out.println("✅ Alert accepted");
            return alertText;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Thread interrupted", e);
        } catch (Exception e) {
            throw new RuntimeException("Error accepting alert: " + e.getMessage(), e);
        }
    }

    /**
     * Dismisses alert popup by clicking Cancel
     */
    public void dismissAlertPopup() {
        try {
            Thread.sleep(1000);

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            Alert alert = wait.until(ExpectedConditions.alertIsPresent());
            System.out.println("✅ Dismissing alert: " + alert.getText());
            alert.dismiss();
            System.out.println("✅ Alert dismissed");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Thread interrupted", e);
        } catch (Exception e) {
            System.out.println("⚠️ No alert to dismiss: " + e.getMessage());
        }
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}
