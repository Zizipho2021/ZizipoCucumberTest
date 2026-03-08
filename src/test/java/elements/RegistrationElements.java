package elements;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class RegistrationElements {

    @FindBy(xpath = "//div[@class='hero-year']")
    public WebElement heroYearText;

    @FindBy(xpath = "//button[@id='signup-toggle']")
    public WebElement navRegisterButton;

    @FindBy(xpath = "//span[normalize-space()='Account']")
    public WebElement verifyAccountText;

    @FindBy(id = "register-firstName")
    public WebElement firstNameField;

    @FindBy(id = "register-lastName")
    public WebElement lastNameField;

    @FindBy(id = "register-email")
    public WebElement emailField;

    @FindBy(id = "register-password")
    public WebElement passwordField;

    @FindBy(id = "register-confirmPassword")
    public WebElement confirmPasswordField;

    @FindBy(xpath = "//select[contains(@id,'register-group')]")
    public WebElement groupDropdown;


    @FindBy(id = "register-submit")
    public WebElement registerButton;

    @FindBy(xpath = "//a[contains(text(), 'Login')]")
    public WebElement loginLink;

    @FindBy(xpath = "//h2[contains(text(), 'Welcome')]")
    public WebElement verifyRegistrationSuccessful;

    @FindBy(xpath = "//span[@class='error-message']")
    public WebElement errorMessage;

    @FindBy(xpath = "//div[contains(@class, 'success') or contains(@class, 'alert-success') or contains(@class, 'modal')]//div[contains(text(), 'Registration submitted successfully. Your account is pending admin approval.')]")
    public WebElement registrationSuccessPopup;

}
