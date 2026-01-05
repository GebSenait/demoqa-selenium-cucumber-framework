package com.demoqa.hooks;

import com.demoqa.base.DriverFactory;
import com.demoqa.utils.ConfigReader;
import com.demoqa.utils.ScreenshotUtils;
import com.demoqa.utils.TestContext;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.WebDriver;

import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;

public class Hooks {

    @Before
    public void setUp() {
        String browser = ConfigReader.get("browser");
        boolean headless = ConfigReader.getBoolean("headless");
        long implicitWaitSeconds = ConfigReader.getLong("implicitWaitSeconds");
        long pageLoadTimeoutSeconds = ConfigReader.getLong("pageLoadTimeoutSeconds");

        DriverFactory.initDriver(browser, headless, pageLoadTimeoutSeconds);
        DriverFactory.getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(implicitWaitSeconds));
    }

    @After
    public void tearDown(Scenario scenario) {
        WebDriver driver = null;
        try {
            driver = DriverFactory.getDriver();
        } catch (Exception ignored) {
        }

        if (scenario.isFailed() && driver != null) {
            Path png = ScreenshotUtils.savePng(driver, scenario.getName());
            try {
                scenario.attach(Files.readAllBytes(png), "image/png", png.getFileName().toString());
            } catch (Exception ignored) {
            }
        }

        DriverFactory.quitDriver();
        TestContext.clear();
    }
}


