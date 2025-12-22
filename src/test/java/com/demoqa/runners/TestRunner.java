package com.demoqa.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

/**
 * TestNG Test Runner for Cucumber BDD tests
 */
@CucumberOptions(
    features = "src/test/resources/features",
    glue = {"com.demoqa.steps", "com.demoqa.hooks"},
    plugin = {
        "pretty",
        "html:test-output/cucumber-reports/cucumber-html-report.html",
        "json:test-output/cucumber-reports/cucumber.json",
        "junit:test-output/cucumber-reports/cucumber.xml"
    },
    monochrome = true,
    dryRun = false,
    tags = "@Login or @Registration"
)
public class TestRunner extends AbstractTestNGCucumberTests {
    // This class serves as the entry point for TestNG to execute Cucumber tests
    // All configuration is done via @CucumberOptions annotation
}
