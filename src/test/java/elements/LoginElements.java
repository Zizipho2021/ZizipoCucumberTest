package elements;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginElements {

    @FindBy(xpath = "//button[@class='nav-item active']//span[contains(text(),'Home')]")
    public WebElement homeButton;

    @FindBy(xpath = "//h2[@id='login-heading']")
    public WebElement VerifyLoginPageIsDisplayed;

    @FindBy(xpath = "//div[@class='nav-user-section']")
    public WebElement navLoginButton;

    @FindBy(id = "login-email")
    public WebElement usernameField;

    @FindBy(id = "login-password")
    public WebElement passwordField;

    @FindBy(id = "login-submit")
    public WebElement loginButton;

    @FindBy(xpath = "//h2[contains(text(),'Welcome back, ')]")
    public WebElement verifyLoginIsSuccessful;

    @FindBy(xpath = "//span[@class='error-message']")
    public WebElement errorMessage;

    // Admin panel access
    @FindBy(xpath = "//a[contains(text(), 'Admin')] | //button[contains(text(), 'Admin')] | //*[contains(@href, 'admin')] | //*[contains(text(), 'Pending')]")
    public WebElement adminPanelLink;

}

