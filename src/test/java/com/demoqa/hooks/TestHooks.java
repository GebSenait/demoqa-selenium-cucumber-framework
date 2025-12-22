package com.demoqa.hooks;

import com.demoqa.base.TestBase;
import com.demoqa.utils.ConfigReader;
import com.demoqa.utils.ScreenshotUtils;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

/**
 * Cucumber hooks for test setup and teardown
 */
public class TestHooks {

    /**
     * Before hook - runs before each scenario
     * Initializes WebDriver
     */
    @Before
    public void setUp(Scenario scenario) {
        System.out.println("=========================================");
        System.out.println("Starting Scenario: " + scenario.getName());
        System.out.println("Scenario Tags: " + scenario.getSourceTagNames());
        System.out.println("=========================================");
        
        // Initialize WebDriver
        TestBase.initializeDriver();
        
        // Create screenshot directory
        ScreenshotUtils.createScreenshotDirectory();
    }

    /**
     * After hook - runs after each scenario
     * Captures screenshot on failure and cleans up WebDriver
     */
    @After
    public void tearDown(Scenario scenario) {
        WebDriver driver = TestBase.getDriver();
        
        // Capture screenshot on failure
        if (scenario.isFailed()) {
            System.out.println("Scenario failed: " + scenario.getName());
            
            boolean screenshotOnFailure = Boolean.parseBoolean(
                ConfigReader.getProperty("screenshot.on.failure", "true")
            );
            
            if (screenshotOnFailure && driver != null) {
                try {
                    // Take screenshot using Cucumber's embed functionality
                    byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
                    scenario.attach(screenshot, "image/png", "Screenshot");
                    
                    // Also save screenshot to file
                    String screenshotPath = ScreenshotUtils.takeScreenshot(
                        driver, 
                        "FAILED_" + scenario.getName().replaceAll(" ", "_")
                    );
                    System.out.println("Screenshot saved: " + screenshotPath);
                } catch (Exception e) {
                    System.err.println("Failed to capture screenshot: " + e.getMessage());
                }
            }
        } else {
            System.out.println("Scenario passed: " + scenario.getName());
        }
        
        System.out.println("=========================================");
        System.out.println("Ending Scenario: " + scenario.getName());
        System.out.println("Status: " + (scenario.isFailed() ? "FAILED" : "PASSED"));
        System.out.println("=========================================\n");
        
        // Quit WebDriver
        TestBase.quitDriver();
    }
}
