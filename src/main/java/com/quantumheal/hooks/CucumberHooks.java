// src/test/java/com/quantumheal/hooks/CucumberHooks.java
package com.quantumheal.hooks;

import com.quantumheal.driver.DriverFactory;
import com.quantumheal.utils.ScenarioContext;
import com.quantumheal.utils.ShutterbugUtils;
import io.cucumber.java.*;
import org.openqa.selenium.WebDriver;
import org.springframework.beans.factory.annotation.Autowired;

public class CucumberHooks {

    private static WebDriver driver;

    @Autowired
    private DriverFactory driverFactory;

    @Autowired
    private ShutterbugUtils shutterbugUtils;

    @Before(order = 0)
    public void setUp(Scenario scenario) {
        driver = driverFactory.createDriver(); // Self-healing driver
        ScenarioContext.setScenario(scenario); // Store for later
    }

    @After(order = 100)
    public void tearDown(Scenario scenario) {
        if (scenario.isFailed()) {
            byte[] screenshot = shutterbugUtils.takeFullPageScreenshotAsByte();
            scenario.attach(screenshot, "image/png", "Failure Screenshot");
        }
        if (driver != null) {
            driver.quit();
        }
    }
}