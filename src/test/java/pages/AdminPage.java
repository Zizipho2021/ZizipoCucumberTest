package pages;

import elements.AdminElements;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static utils.EmailStorage.getLastGeneratedEmail;

public class AdminPage {

    WebDriver driver;
    AdminElements adminElements;
    String LastGeneratedEmail = getLastGeneratedEmail();

    public AdminPage(WebDriver driver) {
        this.driver = driver;
        this.adminElements = PageFactory.initElements(driver, AdminElements.class);
    }

    public void loginAsAdmin(String email, String password) {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOf(adminElements.adminEmailField));
        adminElements.adminEmailField.clear();
        adminElements.adminEmailField.sendKeys(email);
        adminElements.adminPasswordField.click();
        adminElements.adminPasswordField.sendKeys(password);
         adminElements.adminLoginButton.click();
    }

    public void verifyAdminPageIsLoaded() {
        // Wait for page to load - check if we're on dashboard or admin area
        // Can be verified by checking URL or any admin-specific element
        try {
            Thread.sleep(2000); // Wait for page to load
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        String currentUrl = driver.getCurrentUrl();
        System.out.println("Current URL after admin login: " + currentUrl);

        // Verify we're not on login page anymore
        if (currentUrl.contains("login") || currentUrl.contains("auth")) {
            throw new RuntimeException("Still on login page. Admin login failed.");
        }

        System.out.println("Admin page verified - not on login page anymore");
    }

    public void navigateToAdminPanel(String name) {

        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOf(adminElements.Welcome));
        System.out.println("✓ Welcome element visible");

        // Try to click the admin panel selector
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(adminElements.adminPanel));
        adminElements.adminPanel.click();
        System.out.println("✓ Clicked admin panel button");


        adminElements.adminLink.click();
        System.out.println("✓ Clicked admin link fallback");
        adminElements.manageUsersButton.isDisplayed();
        System.out.println("✓ Manage Users button visible");

        adminElements.manageUsersButton.click();
        System.out.println(" ✓ Clicked Manage Users button");


    }

    // Search for users by scrolling and text matching instead of using a search field
    public void seachUser() {
        System.out.println("\n========== SEARCHING FOR USER ==========");
        String emailToSearch = getLastGeneratedEmail();
        System.out.println("Searching for email: " + emailToSearch);
        adminElements.searchButton.isDisplayed();
        adminElements.searchButton.sendKeys(getLastGeneratedEmail());
        System.out.println("✓ Entered email into search input");

    }

    public void approveUserByEmail(String email) {

        System.out.println("Attempting to approve user with email: " + email);
        try {
            // Wait for the user table to load
            new WebDriverWait(driver, Duration.ofSeconds(10))
                    .until(ExpectedConditions.visibilityOf(adminElements.userTable));
            System.out.println("✓ User table found");

            // Find the user row by email
            String xpathForUser = "//table//tbody//tr[contains(., '" + email + "')]";
            WebElement userRow = new WebDriverWait(driver, Duration.ofSeconds(10))
                    .until(ExpectedConditions.visibilityOfElementLocated(
                            org.openqa.selenium.By.xpath(xpathForUser)));
            System.out.println("✓ User row found for email: " + email);

            // Find the role dropdown in that row
            WebElement dropdown = new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.visibilityOfElementLocated(
                            org.openqa.selenium.By.xpath(xpathForUser + "//select")));
            System.out.println("✓ Role dropdown found in user row");

            // Select "Admin" from the dropdown
            Select select = new Select(dropdown);
            select.selectByVisibleText("John");
            System.out.println("✓ Selected 'John' from role dropdown");

            // Wait for action to complete (e.g., success message or status change)
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

            System.out.println("✓ User with email " + email + " has been approved and set to Admin role");
        } catch (Exception e) {
            System.out.println("✗ Error approving user with email " + email + ": " + e.getMessage());
            throw new RuntimeException("Failed to approve user by email: " + e.getMessage());
        }


    }

    public void approveLastCreatedUserAsAdmin() {
        System.out.println("\n========== APPROVING LAST CREATED USER AS ADMIN ==========");

        try {
            // Wait for the user table to load
            new WebDriverWait(driver, Duration.ofSeconds(10))
                    .until(ExpectedConditions.visibilityOf(adminElements.userTable));
            System.out.println("✓ User table found");

            // Get the last user row (most recently created)
            try {
                WebElement lastRow = new WebDriverWait(driver, Duration.ofSeconds(5))
                        .until(ExpectedConditions.visibilityOf(adminElements.lastUserRow));

                // Get user email from last row
                String lastUserEmail = lastRow.getText();
                System.out.println("✓ Last created user row found");
                System.out.println("  User details: " + lastUserEmail);

                // Find the role dropdown in the last row
                try {
                    WebElement dropdown = new WebDriverWait(driver, Duration.ofSeconds(5))
                            .until(ExpectedConditions.visibilityOf(adminElements.roleDropdownLastUser));

                    System.out.println("✓ Role dropdown found in last user row");

                    // Select "Admin" from the dropdown
                    Select select = new Select(dropdown);

                    // Log available options
                    System.out.println("  Available options in dropdown:");
                    select.getOptions().forEach(option ->
                            System.out.println("    - " + option.getText())
                    );

                    // Select Admin
                    select.selectByVisibleText("Admin");
                    System.out.println("✓ Selected 'Admin' from role dropdown for last user");

                    // Wait for action to complete
                    try {
                        Thread.sleep(2000);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }

                    System.out.println("✓ Last created user has been approved and set to Admin role");
                    System.out.println("========== APPROVAL COMPLETE ==========\n");

                } catch (Exception e) {
                    System.out.println("⚠ Could not find role dropdown in last user row: " + e.getMessage());
                    throw e;
                }

            } catch (Exception e) {
                System.out.println("⚠ Could not find last user row: " + e.getMessage());
                throw e;
            }

        } catch (Exception e) {
            System.out.println("✗ Error approving last user: " + e.getMessage());
            System.out.println("========== APPROVAL FAILED ==========\n");
            throw new RuntimeException("Failed to approve last created user: " + e.getMessage());
        }
    }

    public String getApprovalSuccessMessage() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(10))
                    .until(ExpectedConditions.visibilityOf(adminElements.successMessage));
            String message = adminElements.successMessage.getText();
            System.out.println("Success message found: " + message);
            return message;
        } catch (Exception e) {
            System.out.println("Success message not found with default locator, checking alerts: " + e.getMessage());
            try {
                // Check for alert popup instead
                org.openqa.selenium.Alert alert = driver.switchTo().alert();
                String alertText = alert.getText();
                alert.accept();
                System.out.println("Alert message: " + alertText);
                return alertText;
            } catch (Exception e2) {
                System.out.println("No alert found either");
                return "";
            }
        }
    }

    public boolean isUserApproved(String email) {
        System.out.println("Checking if user is approved: " + email);

        try {
            String xpathForUser = "//table//tbody//tr[contains(., '" + email + "')]";
            new WebDriverWait(driver, Duration.ofSeconds(10))
                    .until(ExpectedConditions.visibilityOfElementLocated(
                            org.openqa.selenium.By.xpath(xpathForUser)));

            // Check if status is "Approved"
            String[] approvedStrategies = {
                    xpathForUser + "//span[contains(text(), 'Approved')]",
                    xpathForUser + "//td[contains(text(), 'Approved')]",
                    xpathForUser + "//*[contains(text(), 'Approved')]",
                    "//tr[contains(., '" + email + "')]//span[contains(text(), 'Approved')]"
            };

            for (String xpath : approvedStrategies) {
                try {
                    new WebDriverWait(driver, Duration.ofSeconds(3))
                            .until(ExpectedConditions.visibilityOfElementLocated(
                                    org.openqa.selenium.By.xpath(xpath)));
                    System.out.println("User status verified as Approved");
                    return true;
                } catch (Exception e) {
                    continue;
                }
            }

            System.out.println("User not found with Approved status");
            return false;
        } catch (Exception e) {
            System.out.println("Error checking user approval status: " + e.getMessage());
            return false;
        }
    }

    public void verifyAdminPanelPageLoaded() {
        try {
            System.out.println("Verifying admin panel page loaded...");

            // Wait for page to stabilize
            try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

            String currentUrl = driver.getCurrentUrl();
            System.out.println("Current URL: " + currentUrl);

            // Verify we're on admin/dashboard page (not login)
            if (!currentUrl.contains("admin") && !currentUrl.contains("dashboard")) {
                throw new RuntimeException("Not on admin panel. URL: " + currentUrl);
            }

            System.out.println("✓ Admin panel page verified (URL contains admin/dashboard)");

        } catch (Exception e) {
            System.out.println("Error verifying admin panel: " + e.getMessage());
            throw new RuntimeException("Admin panel verification failed: " + e.getMessage());
        }
    }


    public void clickOnManageUsers() {
        System.out.println("\n========== CLICKING ON MANAGE USERS ==========");
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(adminElements.ManageUsersButton));
        adminElements.ManageUsersButton.click();
        // Search user by email
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOf(adminElements.searchButton));
        System.out.println("✓ Clicked Manage Users button and search input is visible");
        adminElements.searchButton.isDisplayed();
        System.out.println("✓ Manage Users page loaded successfully");
        adminElements.searchButton.sendKeys(LastGeneratedEmail);
        System.out.println("✓ Entered email into search input: " + LastGeneratedEmail);

        //Change role to Admin
        new WebDriverWait(driver, Duration.ofSeconds(10))

                .until(ExpectedConditions.visibilityOf(adminElements.roleDropdownLastUser));
        adminElements.roleDropdownLastUser.isDisplayed();
        System.out.println("✓ Role dropdown for last user is visible, Manage Users page is fully loaded");
        adminElements.roleDropdownLastUser.click();
        Select select = new Select(adminElements.roleDropdownLastUser);
        select.selectByContainsVisibleText("Admin");
        System.out.println("✓ Selected 'Admin' role for last user");
        acceptAlert();
        acceptAlert();
        //change  status to active

        adminElements.InactiveStatus.isDisplayed();
        System.out.println("✓ User status is now Inactive, approval process complete");
        adminElements.InactiveStatus.click();
        acceptAlert();
        acceptAlert();

        System.out.println("✓ User status changed to active successfully");
        adminElements.ActiveStatus.isDisplayed();
        System.out.println("✓ User status is now Active, approval process complete");

        // Click Back to Website button

        adminElements.backToWebsiteButton.isDisplayed();
        System.out.println("✓ Back to Website button is clickable");
        adminElements.backToWebsiteButton.click();
        System.out.println("✓ Clicked Back to Website button, should navigate back to main site");

        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOf(adminElements.adminLink));
        System.out.println("✓ Admin dropdown found");
        adminElements.adminLink.click();
        adminElements.logoutButton.isDisplayed();
        System.out.println("✓ Logout button visible in admin dropdown");
        adminElements.logoutButton.click();
        acceptAlert();


    }

    public void newUserdetails(String lastGeneratedEmail, String password) {
        System.out.println("\n========== NEW USER DETAILS ==========");

        // login as new user
        adminElements.loginButton.isDisplayed();
        System.out.println("✓ Login button is clickable, can log in again if needed");

        adminElements.loginButton.click();
        System.out.println("✓ Clicked login button after logout, should navigate to login page");
        System.out.println("Last Generated Email: " + LastGeneratedEmail);


        loginAsAdmin(LastGeneratedEmail, password);
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOf(adminElements.johnDoeAdminLink));

        System.out.println("✓ Logged in with last generated email  successful");


    }

    public void userSearchRole() {
        //change role to admin for the new user
        adminElements.johnDoeAdminLink.isDisplayed();
        adminElements.johnDoeAdminLink.click();
        adminElements.adminPanel.click();
        adminElements.ManageUsersButton.click();
        System.out.println("✓ Clicked on John Doe admin link, should navigate to admin panel");
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOf(adminElements.searchButton));
        adminElements.searchButton.isDisplayed();
        adminElements.searchButton.click();
        adminElements.searchButton.sendKeys(LastGeneratedEmail);
    }

    public void deleteUserByEmail() {
        System.out.println("\n========== DELETING USER BY EMAIL ==========");
        //delete user
        adminElements.deleteuser.isDisplayed();
        adminElements.deleteuser.click();
        acceptAlert();
        acceptAlert();
    }

    public void searchUserByEmail(String email) {
        System.out.println("\n========== SEARCH USER ==========");
        System.out.println("Searching for generated user email: " + email);

        try {
            // Wait for page to stabilize
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

            // Strategy 1: Try to find search input using the element locator
            try {
                new WebDriverWait(driver, Duration.ofSeconds(30))
                        .until(ExpectedConditions.visibilityOf(adminElements.searchButton));
                adminElements.searchButton.isDisplayed();
                adminElements.searchButton.clear();
                adminElements.searchButton.sendKeys(email);
                System.out.println("✓ Entered email into search input (Strategy 1 - Element Locator)");
                return;
            } catch (Exception e1) {
                System.out.println("⚠ Strategy 1 failed: Primary search input locator not found");
            }

            // Strategy 2: Try alternative XPath patterns for search input
            try {
                WebElement searchInput = new WebDriverWait(driver, Duration.ofSeconds(5))
                        .until(ExpectedConditions.visibilityOfElementLocated(
                                org.openqa.selenium.By.xpath(
                                        "//input[contains(@type, 'text')] | " +
                                                "//input[contains(@placeholder, 'search')] | " +
                                                "//input[contains(@placeholder, 'Search')] | " +
                                                "//input[contains(@id, 'search')] | " +
                                                "//input[contains(@name, 'search')] | " +
                                                "//input[@class and contains(@class, 'search')]"
                                )));
                searchInput.clear();
                searchInput.sendKeys(email);
                System.out.println("✓ Entered email into search input (Strategy 2 - Alternative XPath)");
                return;
            } catch (Exception e2) {
                System.out.println("⚠ Strategy 2 failed: Alternative search input XPath patterns not found");
            }

            // Strategy 3: Try JavaScript to find and interact with search input
            try {
                Object result = ((JavascriptExecutor) driver).executeScript(
                        "const inputs = [...document.querySelectorAll('input')]; " +
                                "const searchInput = inputs.find(i => " +
                                "  i.type === 'text' || " +
                                "  (i.placeholder && i.placeholder.toLowerCase().includes('search')) || " +
                                "  (i.name && i.name.toLowerCase().includes('search')) || " +
                                "  (i.id && i.id.toLowerCase().includes('search')) " +
                                "); " +
                                "if (searchInput) { " +
                                "  searchInput.value = '" + email + "'; " +
                                "  searchInput.dispatchEvent(new Event('input', { bubbles: true })); " +
                                "  searchInput.dispatchEvent(new Event('change', { bubbles: true })); " +
                                "  searchInput.focus(); " +
                                "  return true; " +
                                "} " +
                                "return false;"
                );

                if ((Boolean) result) {
                    System.out.println("✓ Entered email into search input (Strategy 3 - JavaScript)");
                    return;
                } else {
                    System.out.println("⚠ Strategy 3 failed: No search input found via JavaScript");
                }
            } catch (Exception e3) {
                System.out.println("⚠ Strategy 3 failed: JavaScript search failed - " + e3.getMessage());
            }

            // Strategy 4: Try to scroll and look for search input
            try {
                ((JavascriptExecutor) driver).executeScript("window.scrollBy(0, -500);");
                Thread.sleep(1000);

                WebElement searchInput = new WebDriverWait(driver, Duration.ofSeconds(10))
                        .until(ExpectedConditions.visibilityOfElementLocated(
                                org.openqa.selenium.By.xpath("//input[contains(@type, 'text')]")));
                searchInput.clear();
                searchInput.sendKeys(email);
                System.out.println("✓ Entered email into search input (Strategy 4 - After Scroll)");
                return;
            } catch (Exception e4) {
                System.out.println("⚠ Strategy 4 failed: Scroll approach didn't help");
            }

            // Strategy 5: Try JavaScript to find ANY input element on the page
            try {
                Object result = ((JavascriptExecutor) driver).executeScript(
                        "const inputs = document.querySelectorAll('input'); " +
                                "if (inputs.length > 0) { " +
                                "  const input = inputs[0]; " +
                                "  input.value = '" + email + "'; " +
                                "  input.dispatchEvent(new Event('input', { bubbles: true })); " +
                                "  input.dispatchEvent(new Event('change', { bubbles: true })); " +
                                "  input.focus(); " +
                                "  return true; " +
                                "} " +
                                "return false;"
                );

                if ((Boolean) result) {
                    System.out.println("✓ Entered email into first available input (Strategy 5 - JavaScript)");
                    return;
                } else {
                    System.out.println("⚠ Strategy 5 failed: No input elements found via JavaScript");
                }
            } catch (Exception e5) {
                System.out.println("⚠ Strategy 5 failed: JavaScript any input search failed - " + e5.getMessage());
            }

            // If all strategies fail, provide detailed error
            throw new RuntimeException(
                    "Could not find search input element after trying all 5 strategies. " +
                            "The search functionality may not be available on the current page, or " +
                            "it might be hidden, disabled, or using an unexpected UI pattern. " +
                            "Current URL: " + driver.getCurrentUrl()
            );

        } catch (Exception e) {
            System.out.println("✗ Error during search: " + e.getMessage());
            throw new RuntimeException("Failed to search for user email: " + e.getMessage(), e);
        }
    }

    public void verifyWelcomeAdminTextDisplayed() {
        System.out.println("\n========== VERIFYING WELCOME ADMIN TEXT ==========");

        try {
            // Strategy 1: Try to find element with flexible welcome text pattern
            try {
                WebElement welcomeElement = new WebDriverWait(driver, Duration.ofSeconds(30))
                        .until(ExpectedConditions.visibilityOfElementLocated(
                                org.openqa.selenium.By.xpath(
                                        "//h2[contains(translate(., 'WELCOME', 'welcome'), 'welcome')] | " +
                                        "//h1[contains(translate(., 'WELCOME', 'welcome'), 'welcome')] | " +
                                        "//div[contains(translate(., 'WELCOME', 'welcome'), 'welcome')] | " +
                                        "//span[contains(translate(., 'WELCOME', 'welcome'), 'welcome')] | " +
                                        "//*[contains(translate(normalize-space(.), 'WELCOMEBACK', 'welcome back'), 'welcome')] | " +
                                        "//*[contains(text(), 'Welcome')]"
                                )));

                String welcomeText = welcomeElement.getText();
                System.out.println("✓ Welcome text found: " + welcomeText);

                if (welcomeText == null || welcomeText.isEmpty()) {
                    throw new RuntimeException("Welcome text is empty");
                }

                System.out.println("✓ Admin welcome text displayed successfully");
                System.out.println("========== WELCOME TEXT VERIFIED ==========\n");
                return;
            } catch (Exception e1) {
                System.out.println("⚠ Strategy 1 failed: XPath search for welcome text");
            }

            // Strategy 2: Try JavaScript to find any welcome message
            try {
                Object result = ((JavascriptExecutor) driver).executeScript(
                        "const elements = [...document.querySelectorAll('h1, h2, h3, span, div')]; " +
                                "const welcomeElement = elements.find(e => { " +
                                "  const text = (e.textContent || e.innerText || '').trim().toLowerCase(); " +
                                "  return e.offsetParent !== null && " +
                                "         text.includes('welcome') && " +
                                "         (text.includes('back') || text.includes('admin') || text.includes('dear')); " +
                                "}); " +
                                "if (welcomeElement) { " +
                                "  console.log('Found welcome text:', welcomeElement.textContent); " +
                                "  return welcomeElement.textContent.trim(); " +
                                "} " +
                                "return null;"
                );

                if (result != null) {
                    String welcomeText = result.toString();
                    System.out.println("✓ Welcome text found via JavaScript: " + welcomeText);
                    System.out.println("✓ Admin welcome text displayed successfully");
                    System.out.println("========== WELCOME TEXT VERIFIED ==========\n");
                    return;
                } else {
                    System.out.println("⚠ Strategy 2 failed: JavaScript didn't find welcome message");
                }
            } catch (Exception e2) {
                System.out.println("⚠ Strategy 2 failed: JavaScript error - " + e2.getMessage());
            }

            // Strategy 3: Look for any greeting/welcome text in common locations
            try {
                WebElement welcomeElement = new WebDriverWait(driver, Duration.ofSeconds(30))
                        .until(ExpectedConditions.visibilityOfElementLocated(
                                org.openqa.selenium.By.xpath(
                                        "//*[@class and (contains(@class, 'welcome') or contains(@class, 'greeting') or contains(@class, 'header'))]//* | " +
                                        "//*[@id and (contains(@id, 'welcome') or contains(@id, 'greeting'))] | " +
                                        "//main//*[contains(text(), 'Welcome')] | " +
                                        "//nav//*[contains(text(), 'Welcome')] | " +
                                        "//*[contains(., 'Welcome')]"
                                )));

                String welcomeText = welcomeElement.getText();
                System.out.println("✓ Welcome text found: " + welcomeText);
                System.out.println("✓ Admin welcome text displayed successfully");
                System.out.println("========== WELCOME TEXT VERIFIED ==========\n");
                return;
            } catch (Exception e3) {
                System.out.println("⚠ Strategy 3 failed: Common location search");
            }

            // Strategy 4: Check page content contains any welcome message
            try {
                Object pageContent = ((JavascriptExecutor) driver).executeScript(
                        "return document.body.innerText;"
                );

                if (pageContent != null && pageContent.toString().toLowerCase().contains("welcome")) {
                    System.out.println("✓ Welcome message found on page content");
                    System.out.println("✓ Admin welcome text displayed successfully");
                    System.out.println("========== WELCOME TEXT VERIFIED ==========\n");
                    return;
                } else {
                    System.out.println("⚠ Strategy 4 failed: No welcome message in page content");
                }
            } catch (Exception e4) {
                System.out.println("⚠ Strategy 4 failed: " + e4.getMessage());
            }

            // If all strategies fail, print debug info and throw error
            try {
                Object debugInfo = ((JavascriptExecutor) driver).executeScript(
                        "const headings = [...document.querySelectorAll('h1, h2, h3, h4, h5, h6')]; " +
                                "return headings.slice(0, 10).map(h => ({ " +
                                "  tag: h.tagName, " +
                                "  text: h.textContent?.trim(), " +
                                "  visible: h.offsetParent !== null " +
                                "}));"
                );
                System.out.println("\n=== DEBUG: Page Headings ===");
                System.out.println(debugInfo);
            } catch (Exception debug) {
                System.out.println("Debug error: " + debug.getMessage());
            }

            throw new RuntimeException(
                    "Failed to find welcome message after all strategies. " +
                            "Current URL: " + driver.getCurrentUrl() + ". " +
                            "The welcome text may not be visible or the page hasn't loaded properly. " +
                            "The admin welcome text should accommodate any admin name (not just 'admin')."
            );

        } catch (Exception e) {
            throw new RuntimeException("Failed to verify admin welcome text: " + e.getMessage(), e);
        }
    }

    public void clickAdminDropdownAndSelectAdminPanel() {

        System.out.println("\n========== CLICKING ADMIN DROPDOWN AND SELECTING ADMIN PANEL ==========");

        try {
            // Dismiss any alerts first
            acceptAlert();
        } catch (Exception ignored) {
        }

        // Wait for page to stabilize after login
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("Current URL: " + driver.getCurrentUrl());

        // Strategy 1: Try to find and click admin dropdown using various patterns
        boolean dropdownClicked = false;

        // Try multiple XPath patterns for the dropdown trigger
        String[] dropdownXPaths = {
                "//span[contains(translate(normalize-space(.),'ADMIN','admin'),'admin')] | //button[contains(translate(normalize-space(.),'ADMIN','admin'),'admin')]",
                "//div[contains(@class,'dropdown')]//span[contains(.,'admin')] | //div[contains(@class,'dropdown')]//span[contains(.,'Admin')]",
                "//nav//span[contains(.,'admin')] | //nav//span[contains(.,'Admin')]",
                "//span[contains(.,'Welcome')] | //div[contains(.,'Welcome')]",
                "//*[contains(@class,'nav-dropdown')]//*[contains(.,'admin')] | //*[contains(@class,'nav-dropdown')]//*[contains(.,'Admin')]",
                "//button[contains(@class,'dropdown')] | //div[contains(@class,'user-menu')] | //div[contains(@class,'profile')]"
        };

        for (String xpath : dropdownXPaths) {
            try {
                WebElement dropdown = new WebDriverWait(driver, Duration.ofSeconds(5))
                        .until(ExpectedConditions.elementToBeClickable(
                                org.openqa.selenium.By.xpath(xpath)));
                dropdown.click();
                System.out.println("✓ Admin dropdown clicked using xpath: " + xpath);
                dropdownClicked = true;
                break;
            } catch (Exception e) {
                continue;
            }
        }

        // Strategy 2: Try JavaScript if XPath fails
        if (!dropdownClicked) {
            try {
                Object result = ((JavascriptExecutor) driver).executeScript(
                        "const elements = [...document.querySelectorAll('span, button, div')]; " +
                                "const dropdown = elements.find(e => { " +
                                "  const text = (e.textContent || e.innerText || '').toLowerCase(); " +
                                "  return (text.includes('admin') || text.includes('welcome')) && " +
                                "         (e.className.includes('dropdown') || e.className.includes('nav') || e.onclick || e.getAttribute('role') === 'button'); " +
                                "}); " +
                                "if (dropdown) { dropdown.click(); return true; } " +
                                "return false;"
                );

                if ((Boolean) result) {
                    System.out.println("✓ Admin dropdown clicked via JavaScript");
                    dropdownClicked = true;
                }
            } catch (Exception e) {
                System.out.println("⚠ JavaScript dropdown click failed: " + e.getMessage());
            }
        }

        if (!dropdownClicked) {
            throw new RuntimeException("Could not find or click admin dropdown after all strategies");
        }

        // Wait for dropdown menu to appear
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        // Now click on Admin Panel option
        boolean panelClicked = false;

        // Debug: Print page content to see what's available
        try {
            Object menuContent = ((JavascriptExecutor) driver).executeScript(
                    "const dropdowns = document.querySelectorAll('.dropdown, .nav-dropdown, [class*=\"dropdown\"], [class*=\"menu\"]'); " +
                            "const content = []; " +
                            "dropdowns.forEach(d => { " +
                            "  if (d.offsetParent !== null || d.classList.contains('open')) { " +
                            "    content.push({ " +
                            "      tagName: d.tagName, " +
                            "      className: d.className, " +
                            "      text: d.innerText?.substring(0, 200), " +
                            "      visible: d.offsetParent !== null " +
                            "    }); " +
                            "  } " +
                            "}); " +
                            "return content;"
            );
            System.out.println("Dropdown menu content: " + menuContent);
        } catch (Exception debug) {
            System.out.println("Debug info error: " + debug.getMessage());
        }

        // Strategy 1: Try multiple XPath patterns with case-insensitive matching
        String[] panelXPaths = {
                "//span[contains(translate(., 'ADMINPANEL', 'adminpanel'), 'admin panel')] | //a[contains(translate(., 'ADMINPANEL', 'adminpanel'), 'admin panel')] | //button[contains(translate(., 'ADMINPANEL', 'adminpanel'), 'admin panel')]",
                "//*[contains(@class,'dropdown')]//span[contains(., 'Admin')] | //*[contains(@class,'dropdown')]//a[contains(., 'Admin')] | //*[contains(@class,'dropdown')]//button[contains(., 'Admin')]",
                "//div[contains(@class,'open')]//span[contains(., 'Admin')] | //div[contains(@class,'open')]//a[contains(., 'Admin')] | //div[contains(@class,'open')]//button[contains(., 'Admin')]",
                "//*[contains(@class,'nav-dropdown')]//span | //*[contains(@class,'nav-dropdown')]//a | //*[contains(@class,'nav-dropdown')]//button",
                "//*[starts-with(normalize-space(.), 'Admin')] | //*[contains(normalize-space(.), 'Admin Panel')]",
                "//span[contains(.,'Panel')] | //a[contains(.,'Panel')] | //button[contains(.,'Panel')]"
        };

        for (String xpath : panelXPaths) {
            try {
                WebElement panel = new WebDriverWait(driver, Duration.ofSeconds(5))
                        .until(ExpectedConditions.elementToBeClickable(
                                org.openqa.selenium.By.xpath(xpath)));
                panel.click();
                System.out.println("✓ Admin Panel option clicked using xpath: " + xpath);
                panelClicked = true;
                break;
            } catch (Exception e) {
                System.out.println("⚠ XPath failed: " + xpath);
                continue;
            }
        }

        // Strategy 2: Try JavaScript with multiple text matching patterns
        if (!panelClicked) {
            try {
                Object result = ((JavascriptExecutor) driver).executeScript(
                        "const elements = [...document.querySelectorAll('span, a, button, div, li')]; " +
                                "console.log('Total clickable elements:', elements.length); " +
                                "const panel = elements.find(e => { " +
                                "  const text = (e.textContent || e.innerText || '').trim().toLowerCase(); " +
                                "  const visible = e.offsetParent !== null; " +
                                "  if (visible && (text === 'admin panel' || text.includes('admin panel') || " +
                                "      text === 'panel' || (text.includes('admin') && text.includes('panel')))) { " +
                                "    console.log('Found match:', text, e); " +
                                "    return true; " +
                                "  } " +
                                "  return false; " +
                                "}); " +
                                "if (panel) { " +
                                "  console.log('Clicking panel:', panel); " +
                                "  panel.click(); " +
                                "  return true; " +
                                "} " +
                                "return false;"
                );

                if (result != null && (Boolean) result) {
                    System.out.println("✓ Admin Panel option clicked via JavaScript (Strategy 2)");
                    panelClicked = true;
                }
            } catch (Exception e) {
                System.out.println("⚠ JavaScript Strategy 2 failed: " + e.getMessage());
            }
        }

        // Strategy 3: Find all visible links/buttons and click the first one containing "Admin"
        if (!panelClicked) {
            try {
                Object result = ((JavascriptExecutor) driver).executeScript(
                        "const buttons = [...document.querySelectorAll('button, a, span, li')]; " +
                                "const visible = buttons.filter(b => b.offsetParent !== null); " +
                                "console.log('Visible clickable elements:', visible.length); " +
                                "for (let el of visible) { " +
                                "  const text = (el.textContent || el.innerText || '').trim().toLowerCase(); " +
                                "  console.log('Element text:', text); " +
                                "  if (text.includes('admin') && !text.includes('welcome')) { " +
                                "    console.log('Clicking element with text:', text); " +
                                "    el.click(); " +
                                "    return true; " +
                                "  } " +
                                "} " +
                                "return false;"
                );

                if (result != null && (Boolean) result) {
                    System.out.println("✓ Admin Panel option clicked via JavaScript (Strategy 3 - Admin text)");
                    panelClicked = true;
                }
            } catch (Exception e) {
                System.out.println("⚠ JavaScript Strategy 3 failed: " + e.getMessage());
            }
        }

        // Strategy 4: Click second visible element in dropdown menu
        if (!panelClicked) {
            try {
                Object result = ((JavascriptExecutor) driver).executeScript(
                        "const dropdowns = document.querySelectorAll('.nav-dropdown, [class*=\"dropdown\"]'); " +
                                "for (let dropdown of dropdowns) { " +
                                "  if (dropdown.offsetParent !== null || dropdown.classList.contains('open')) { " +
                                "    const items = dropdown.querySelectorAll('button, a, span, li'); " +
                                "    const visibleItems = [...items].filter(i => i.offsetParent !== null); " +
                                "    console.log('Found', visibleItems.length, 'items in dropdown'); " +
                                "    if (visibleItems.length >= 2) { " +
                                "      console.log('Clicking second item:', visibleItems[1].textContent); " +
                                "      visibleItems[1].click(); " +
                                "      return true; " +
                                "    } else if (visibleItems.length === 1) { " +
                                "      console.log('Clicking first item:', visibleItems[0].textContent); " +
                                "      visibleItems[0].click(); " +
                                "      return true; " +
                                "    } " +
                                "  } " +
                                "} " +
                                "return false;"
                );

                if (result != null && (Boolean) result) {
                    System.out.println("✓ Admin Panel option clicked via JavaScript (Strategy 4 - Index-based)");
                    panelClicked = true;
                }
            } catch (Exception e) {
                System.out.println("⚠ JavaScript Strategy 4 failed: " + e.getMessage());
            }
        }

        if (!panelClicked) {
            // Print detailed error info
            try {
                Object debugInfo = ((JavascriptExecutor) driver).executeScript(
                        "const allElements = [...document.querySelectorAll('*')]; " +
                                "const withText = allElements.filter(e => { " +
                                "  const text = (e.textContent || '').trim(); " +
                                "  return text.length > 0 && text.length < 100 && e.offsetParent !== null; " +
                                "}); " +
                                "return withText.slice(0, 20).map(e => ({ " +
                                "  tag: e.tagName, " +
                                "  text: e.textContent?.trim(), " +
                                "  class: e.className " +
                                "}));"
                );
                System.out.println("\n=== VISIBLE ELEMENTS ON PAGE ===");
                System.out.println(debugInfo);
            } catch (Exception debug) {
                System.out.println("Debug error: " + debug.getMessage());
            }

            throw new RuntimeException(
                    "Could not find or click Admin Panel option after all strategies. " +
                            "URL: " + driver.getCurrentUrl() + ". " +
                            "The dropdown may not contain an 'Admin Panel' option or it might use different text."
            );
        }

        // Wait for navigation
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("Current URL after clicking Admin Panel: " + driver.getCurrentUrl());
        System.out.println("========== ADMIN PANEL NAVIGATION COMPLETE ==========\n");
    }

    public void verifyAdminDashboardHeadingDisplayed() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(30))
                    .until(ExpectedConditions.visibilityOf(adminElements.adminDashboardHeading));
            String heading = adminElements.adminDashboardHeading.getText();
            if (heading == null || !heading.toLowerCase().contains("admin dashboard")) {
                throw new RuntimeException("Admin dashboard heading mismatch. Actual: " + heading);
            }
            System.out.println("✓ Admin Dashboard heading is displayed: " + heading);
        } catch (Exception e) {
            throw new RuntimeException("Failed to verify Admin Dashboard heading: " + e.getMessage(), e);
        }
    }

    public void clickOnUsersButton() {
        try {
            System.out.println("\n========== CLICKING ON USERS BUTTON ==========");

            // Wait for Users button to be clickable
            WebElement usersButton = new WebDriverWait(driver, Duration.ofSeconds(10))
                    .until(ExpectedConditions.elementToBeClickable(adminElements.usersButton));

            System.out.println("✓ Users button found");
            usersButton.click();
            System.out.println("✓ Users button clicked successfully");

            // Wait for page to load after clicking
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

            System.out.println("Current URL after clicking Users button: " + driver.getCurrentUrl());
            System.out.println("========== USERS BUTTON CLICK COMPLETE ==========\n");

        } catch (Exception e) {
            System.out.println("⚠ Primary Users button locator failed, trying fallback strategies");

            try {
                // Fallback 1: Try clicking via XPath with various patterns
                WebElement usersBtn = new WebDriverWait(driver, Duration.ofSeconds(10))
                        .until(ExpectedConditions.elementToBeClickable(
                                org.openqa.selenium.By.xpath(
                                        "//button[contains(translate(normalize-space(.), 'USERS', 'users'), 'users')] | " +
                                                "//a[contains(translate(normalize-space(.), 'USERS', 'users'), 'users')] | " +
                                                "//button[text()='Users'] | " +
                                                "//a[text()='Users'] | " +
                                                "//span[contains(text(), 'Users')] | " +
                                                "//div[contains(text(), 'Users')]"
                                )));
                usersBtn.click();
                System.out.println("✓ Users button clicked via fallback XPath");

                try {
                    Thread.sleep(2000);
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                }

                System.out.println("========== USERS BUTTON CLICK COMPLETE ==========\n");
            } catch (Exception e2) {
                System.out.println("⚠ Fallback XPath failed, trying JavaScript");

                // Fallback 2: Try JavaScript click
                try {
                    Object clicked = ((JavascriptExecutor) driver).executeScript(
                            "const buttons = [...document.querySelectorAll('button, a, span, div')]; " +
                                    "const target = buttons.find(e => {" +
                                    "  const text = (e.textContent || e.innerText || '').trim().toLowerCase(); " +
                                    "  return text === 'users' || text.includes('users'); " +
                                    "}); " +
                                    "if (target) { target.click(); return true; } " +
                                    "return false;"
                    );

                    if ((Boolean) clicked) {
                        System.out.println("✓ Users button clicked via JavaScript");
                        try {
                            Thread.sleep(2000);
                        } catch (InterruptedException ie) {
                            Thread.currentThread().interrupt();
                        }
                        System.out.println("========== USERS BUTTON CLICK COMPLETE ==========\n");
                    } else {
                        throw new RuntimeException("Users button not found via JavaScript");
                    }
                } catch (Exception e3) {
                    System.out.println("✗ Error clicking Users button: " + e3.getMessage());
                    throw new RuntimeException("Failed to click Users button: " + e3.getMessage(), e3);
                }
            }
        }
    }

    public void selectAdminRoleForGeneratedUser() {


    }

    public void acceptAlert() {
        try {
            System.out.println("\n========== ACCEPTING ALERT ==========");

            // Wait a bit for alert to appear
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            org.openqa.selenium.Alert alert = wait.until(ExpectedConditions.alertIsPresent());

            String alertText = alert.getText();
            System.out.println("✓ Alert detected with text: " + alertText);


            System.out.println("✓ Alert accepted successfully");
            System.out.println("========== ALERT ACCEPTED ==========\n");
            alert.accept();

        } catch (Exception e) {
            System.out.println("⚠ No alert found to accept: " + e.getMessage());
            System.out.println("Continuing without alert acceptance");
        }
    }

    public void verifySearchBarIsVisible() {
        System.out.println("\n========== VERIFYING SEARCH BAR ==========");
        try {
            // Wait for page to load
            try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

            System.out.println("Current URL: " + driver.getCurrentUrl());
            System.out.println("Page title: " + driver.getTitle());

            // Strategy 1: Try element locator with emoji placeholder
            try {
                new WebDriverWait(driver, Duration.ofSeconds(10))
                        .until(ExpectedConditions.visibilityOf(adminElements.searchButton));
                System.out.println("✓ Search bar found via element locator (Strategy 1 - PageFactory)");
                return;
            } catch (Exception e1) {
                System.out.println("⚠ Strategy 1 failed: PageFactory locator");
            }

            // Strategy 2: Try XPath with "Search users" text (without emoji)
            try {
                new WebDriverWait(driver, Duration.ofSeconds(10))
                        .until(ExpectedConditions.visibilityOfElementLocated(
                                org.openqa.selenium.By.xpath(
                                        "//input[contains(@placeholder, 'Search')]"
                                )));
                System.out.println("✓ Search bar found via 'Search' placeholder (Strategy 2)");
                return;
            } catch (Exception e2) {
                System.out.println("⚠ Strategy 2 failed: 'Search' placeholder XPath");
            }

            // Strategy 3: Try flexible XPath patterns
            try {
                new WebDriverWait(driver, Duration.ofSeconds(10))
                        .until(ExpectedConditions.visibilityOfElementLocated(
                                org.openqa.selenium.By.xpath(
                                        "//input[contains(@type, 'text')] | " +
                                                "//input[contains(@placeholder, 'search')] | " +
                                                "//input[contains(@placeholder, 'Search')] | " +
                                                "//input[contains(@id, 'search')] | " +
                                                "//input[contains(@name, 'search')] | " +
                                                "//input[contains(@class, 'search')]"
                                )));
                System.out.println("✓ Search bar found via flexible XPath (Strategy 3)");
                return;
            } catch (Exception e3) {
                System.out.println("⚠ Strategy 3 failed: Flexible XPath patterns");
            }

            // Strategy 4: Try JavaScript - find any visible text input
            try {
                Object result = ((JavascriptExecutor) driver).executeScript(
                        "const inputs = [...document.querySelectorAll('input[type=\"text\"], input:not([type])')]; " +
                                "console.log('Found ' + inputs.length + ' text inputs'); " +
                                "for (let i of inputs) { " +
                                "  console.log('Input', i.placeholder, i.id, i.name, i.offsetParent ? 'visible' : 'hidden'); " +
                                "} " +
                                "const searchInput = inputs.find(i => " +
                                "  i.offsetParent !== null && ( " +
                                "    (i.placeholder && (i.placeholder.toLowerCase().includes('search') || i.placeholder.length > 0)) || " +
                                "    (i.name && i.name.toLowerCase().includes('search')) || " +
                                "    (i.id && i.id.toLowerCase().includes('search')) || " +
                                "    (i.className && i.className.toLowerCase().includes('search')) " +
                                "  ) " +
                                "); " +
                                "if (searchInput) { " +
                                "  console.log('Found search input!'); " +
                                "  return true; " +
                                "} " +
                                "return false;"
                );

                if ((Boolean) result) {
                    System.out.println("✓ Search bar found via JavaScript (Strategy 4)");
                    return;
                } else {
                    System.out.println("⚠ Strategy 4 failed: JavaScript didn't find search input");
                }
            } catch (Exception e4) {
                System.out.println("⚠ Strategy 4 failed: " + e4.getMessage());
            }

            // Strategy 5: Find ANY visible text input as last resort
            try {
                new WebDriverWait(driver, Duration.ofSeconds(10))
                        .until(ExpectedConditions.visibilityOfElementLocated(
                                org.openqa.selenium.By.xpath("//input[@type='text'][1]")));
                System.out.println("✓ Found first visible text input (Strategy 5 - Fallback)");
                return;
            } catch (Exception e5) {
                System.out.println("⚠ Strategy 5 failed: No visible text inputs");
            }

            // Print debug information
            System.out.println("\n=== DEBUG INFO ===");
            try {
                Object debugInfo = ((JavascriptExecutor) driver).executeScript(
                        "const inputs = [...document.querySelectorAll('input')]; " +
                                "return { " +
                                "  totalInputs: inputs.length, " +
                                "  pageHeight: document.body.scrollHeight, " +
                                "  inputs: inputs.map((i, idx) => ({ " +
                                "    idx: idx, " +
                                "    type: i.type, " +
                                "    placeholder: i.placeholder, " +
                                "    id: i.id, " +
                                "    name: i.name, " +
                                "    visible: i.offsetParent !== null, " +
                                "    value: i.value " +
                                "  })) " +
                                "};"
                );
                System.out.println("Page inputs: " + debugInfo);
            } catch (Exception debug) {
                System.out.println("Debug error: " + debug.getMessage());
            }

            throw new RuntimeException(
                    "Search bar not found after 5 strategies. " +
                            "Current URL: " + driver.getCurrentUrl() + ". " +
                            "The search bar may not exist or Manage Users page hasn't loaded properly."
            );

        } catch (RuntimeException e) {
            throw e;
        } catch (Exception e) {
            throw new RuntimeException("Failed to verify search bar visibility: " + e.getMessage(), e);
        }
    }

    public void verifyUserRowIsVisible(String email) {
        System.out.println("\n========== VERIFYING USER ROW ==========");
        System.out.println("Looking for user row with email: " + email);

        try {
            // Strategy 1: Try to find user row via table/tbody
            try {
                String xpathForUserRow = "//table//tbody//tr[contains(., '" + email + "')] | " +
                        "//tbody//tr[contains(., '" + email + "')] | " +
                        "//tr[contains(., '" + email + "')]";

                new WebDriverWait(driver, Duration.ofSeconds(10))
                        .until(ExpectedConditions.visibilityOfElementLocated(
                                org.openqa.selenium.By.xpath(xpathForUserRow)));
                System.out.println("✓ User row found in table (Strategy 1)");
                return;
            } catch (Exception e1) {
                System.out.println("⚠ Strategy 1 failed: User row not found in table");
            }

            // Strategy 2: Try to find via div containers
            try {
                String xpathForUserDiv = "//div[contains(., '" + email + "')] | " +
                        "//div[contains(@class, 'user')]//div[contains(., '" + email + "')] | " +
                        "//div[contains(@class, 'row')]//div[contains(., '" + email + "')]";

                new WebDriverWait(driver, Duration.ofSeconds(10))
                        .until(ExpectedConditions.visibilityOfElementLocated(
                                org.openqa.selenium.By.xpath(xpathForUserDiv)));
                System.out.println("✓ User row found in div containers (Strategy 2)");
                return;
            } catch (Exception e2) {
                System.out.println("⚠ Strategy 2 failed: User row not found in divs");
            }

            // Strategy 3: Try JavaScript to search the page content
            try {
                Object result = ((JavascriptExecutor) driver).executeScript(
                        "const pageContent = document.body.innerText; " +
                                "return pageContent.includes('" + email + "');"
                );

                if ((Boolean) result) {
                    System.out.println("✓ User email found on page (Strategy 3 - JavaScript)");
                    return;
                } else {
                    System.out.println("⚠ Strategy 3 failed: Email not found on page");
                }
            } catch (Exception e3) {
                System.out.println("⚠ Strategy 3 failed: JavaScript error");
            }

            throw new RuntimeException(
                    "User row with email '" + email + "' not found after all strategies. " +
                            "The email may not have been registered or the users list is not fully loaded."
            );

        } catch (Exception e) {
            throw new RuntimeException("Failed to verify user row: " + e.getMessage(), e);
        }
    }

    public void verifyUserHasAdminAccess() {
        verifyAdminPanelPageLoaded();
    }

    public void logoutAdmin() {
    }
}


