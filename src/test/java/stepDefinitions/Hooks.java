package stepDefinitions;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import utils.Base;

public class Hooks extends Base {

    @Before
    public void setUp(Scenario scenario) {
        System.out.println("\n========== Starting Scenario: " + scenario.getName() + " ==========");
    }

    @After
    public void tearDown(Scenario scenario) {
        System.out.println("\n========== Finished Scenario: " + scenario.getName() + " ==========");
        System.out.println("Scenario Status: " + scenario.getStatus());

        // TEARDOWN DISABLED - Browser will remain open
        // Uncomment the following lines if you want to close the browser after each scenario:
        // if (driver != null) {
        //     driver.quit();
        //     System.out.println("Browser closed");
        // }

        System.out.println("Browser kept open for inspection");
    }
}

