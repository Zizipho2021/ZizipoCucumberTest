package utils;

import org.openqa.selenium.WebDriver;
import pages.AdminPage;
import pages.LoginPage;
import pages.RegistrationPage;

public class Base {

    // Singleton driver instance - shared across all scenarios (TEARDOWN DISABLED)
    private static WebDriver sharedDriver = null;

    // Initialize driver only once
    protected final WebDriver driver = getDriver();

    public LoginPage loginPage = new LoginPage(driver);
    public RegistrationPage registrationPage = new RegistrationPage(driver);
    public AdminPage adminPage = new AdminPage(driver);

    /**
     * Get or create the singleton WebDriver instance
     * The browser will NOT be closed automatically (teardown disabled)
     */
    private static WebDriver getDriver() {
        if (sharedDriver == null) {
            BrowserFactory browserFactory = new BrowserFactory();
            sharedDriver = browserFactory.startBrowser("chrome", "https://ndosisimplifiedautomation.vercel.app/");
            System.out.println("✓ New browser instance created (will remain open - teardown disabled)");
        }
        return sharedDriver;
    }

    /**
     * Call this method manually if you want to close the browser
     * (Teardown is disabled by default)
     */
    public static void closeBrowser() {
        if (sharedDriver != null) {
            sharedDriver.quit();
            sharedDriver = null;
            System.out.println("✓ Browser closed manually");
        }
    }
}
