package com.tjxself.runners;

import com.tjxself.utils.TestContext;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

@CucumberOptions(
    features = "src/test/resources/features",
    glue = {"com.tjxself.stepdefinition", "com.tjxself.utils"},
    plugin = {"pretty", "html:target/cucumber-reports"},
    monochrome = true
)
public class TestRunner extends AbstractTestNGCucumberTests {

    private TestContext testContext;

    @BeforeSuite
    public void setUpSuite() {
        testContext = new TestContext();
    }

    @AfterSuite
    public void tearDownSuite() {
        if (testContext != null) {
            testContext.quitDriver();
        }
    }
}
