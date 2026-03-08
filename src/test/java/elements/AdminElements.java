package elements;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AdminElements {

    @FindBy(id = "login-email")
    public WebElement adminEmailField;

    @FindBy(id = "login-password")
    public WebElement adminPasswordField;

    @FindBy(id = "login-submit")
    public WebElement adminLoginButton;

    // Admin panel trigger in top nav
    @FindBy(xpath = "//span[contains(.,'Admin Panel')]")
    public WebElement adminPanel;

    // Admin link/label fallback
    @FindBy(xpath = "//span[contains(.,'admin')]")
    public WebElement adminLink;
    @FindBy(xpath = "//span[contains(.,'John')]")
    public WebElement johnDoeAdminLink;

    // Admin panel heading verification
    @FindBy(xpath = "//h2[contains(.,'Admin Panel')] | //h1[contains(.,'Admin')]")
    public WebElement adminPanelHeading;

    // Users tab/button inside admin panel
    @FindBy(xpath = "//button[contains(translate(normalize-space(.),'USERS','users'),'users')] | //a[contains(translate(normalize-space(.),'USERS','users'),'users')] | //span[contains(translate(normalize-space(.),'USERS','users'),'users')]")
    public WebElement usersButton;

    // User table/list container
    @FindBy(xpath = "//table | //tbody | //div[contains(@class,'user')] | //div[contains(@class,'admin-main-content')]")
    public WebElement userTable;

    // Last user row in table (most recent/newly created user)
    @FindBy(xpath = "//tbody/tr[last()]")
    public WebElement lastUserRow;

    // Role dropdown in last user row
    @FindBy(xpath = "//tbody/tr[1]/td[4]/select[1]")
    public WebElement roleDropdownLastUser;

    // Any role dropdowns in the user list
    @FindBy(xpath = "//tbody//select | //select[contains(@name,'role')] | //select[contains(@id,'role')]")
    public WebElement roleDropdown;

    @FindBy(xpath = "//button[contains(text(), 'Reject')] | //a[contains(text(), 'Reject')]")
    public WebElement rejectButton;

    // Success message - check multiple locations
    @FindBy(xpath = "//div[contains(@class, 'success')] | //span[contains(@class, 'success')] | //*[contains(text(), 'successfully')] | //*[contains(text(), 'approved')]")
    public WebElement successMessage;

    @FindBy(xpath = "//span[contains(text(), 'Pending')] | //*[contains(@class, 'status-pending')] | //*[contains(text(), 'Pending')]")
    public WebElement pendingStatus;

    @FindBy(xpath = "//button[contains(translate(normalize-space(.),'MANAGE USERS','manage users'),'manage users')] | //a[contains(translate(normalize-space(.),'MANAGE USERS','manage users'),'manage users')] | //span[contains(translate(normalize-space(.),'MANAGE USERS','manage users'),'manage users')] | //button[contains(translate(normalize-space(.),'USERS','users'),'users')] | //a[contains(translate(normalize-space(.),'USERS','users'),'users')]")
    public WebElement ManageUsersButton;


    @FindBy(xpath = "//h2[contains(translate(., 'WELCOME', 'welcome'), 'welcome')] | " +
            "//h1[contains(translate(., 'WELCOME', 'welcome'), 'welcome')] | " +
            "//div[contains(translate(., 'WELCOME', 'welcome'), 'welcome')] | " +
            "//span[contains(translate(., 'WELCOME', 'welcome'), 'welcome')] | " +
            "//*[contains(text(), 'Welcome')]")
    public WebElement Welcome;


    @FindBy(xpath = "//input[contains(@placeholder,'\uD83D\uDD0D Search users...')]")
    public WebElement searchButton;

    @FindBy(xpath = "//select[contains(@fdprocessedid,'aansk')]")
    public WebElement ChanetoAdminRole;

    // Admin Dashboard heading verification (with emoji)
    @FindBy(xpath = "//h1[contains(.,'Admin Dashboard')] | //h2[contains(.,'Admin Dashboard')] | //*[contains(text(),'Admin Dashboard')]")
    public WebElement adminDashboardHeading;

    //Manage Users heading verification
    @FindBy(xpath = "//div[@class='admin-main-content']//button[1]")
    public WebElement manageUsersButton;

    @FindBy(xpath = "//button[contains(.,'❌ Inactive')]")
    public WebElement InactiveStatus;
    @FindBy(xpath = "//button[contains(.,'✅ Active')]")
    public WebElement ActiveStatus;
    @FindBy(xpath = "//button[contains(.,'← Back to Website')]")
    public WebElement backToWebsiteButton;
    @FindBy(xpath = "//div[@class='nav-dropdown open']//button[5]")
    public WebElement logoutButton;
    @FindBy(xpath = "//span[contains(.,'Login')]")
    public WebElement loginButton;
    @FindBy(xpath = "//button[contains(.,'\uD83D\uDDD1\uFE0F')]")
    public WebElement deleteuser;
}
