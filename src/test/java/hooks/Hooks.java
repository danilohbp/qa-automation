package hooks;


import core.ConfigReader;
import core.DriverFactory;
import core.HooksSupport;
import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class Hooks {

    @Before("@ui")
    public void beforeUiScenario(Scenario scenario) {
        HooksSupport.logScenarioStart(scenario);
        DriverFactory.startDriver();
    }

    @AfterStep
    public void afterStep() {
        boolean debug = Boolean.parseBoolean(ConfigReader.get("debugMode"));
        if (debug) {
            try {
                Thread.sleep(Long.parseLong(ConfigReader.get("stepDelayMs")));
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    @After("@ui")
    public void afterUiScenario(Scenario scenario) {
        try {
            if (scenario.isFailed()) {
                HooksSupport.attachScreenshotOnFailure(scenario);
                HooksSupport.saveScreenshot(scenario);
            }
        } finally {
            HooksSupport.logScenarioEnd(scenario);
            DriverFactory.quitDriver();
        }
    }
}
