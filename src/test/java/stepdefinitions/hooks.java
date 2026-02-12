package stepdefinitions;


import base.BaseClass;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import utils.DriverFactory;
import utils.ExtentManager;

public class hooks {

    @Before
    public void beforeScenario() {
        // Start driver
        if (BaseClass.getDriver() == null) {
            DriverFactory.initDriver();
        }

        // Start extent lazily (won’t crash class load)
        ExtentManager.getExtent();
    }

    @After
    public void afterScenario(Scenario scenario) {
        try {
            // You can add screenshot code here if you already have it
        } catch (Exception ignored) {}

        try {
            DriverFactory.quitDriver();
        } catch (Exception ignored) {}
    }
}