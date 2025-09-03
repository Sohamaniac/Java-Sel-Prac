package com.tjxself.utils;


import org.testng.ITestResult;
import org.testng.annotations.*;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import com.tjxself.config.ConfigReader;

//import atu.testrecorder.ATUTestRecorder; // Import the video recorder class

import java.io.File;
import java.io.IOException;
//import java.lang.reflect.Method;
import java.nio.file.*;


public class BaseTestClass {
    // protected ATUTestRecorder recorder; // Declare the recorder object
    protected TestContext testContext;

    @BeforeClass
    public void setUp() throws Exception {
        // Ensure the videos directory exists
        Files.createDirectories(Paths.get("videos"));

        // Initialize TestContext if not already done (for non-Cucumber tests)
        if (testContext == null) {
            testContext = new TestContext();
        }

        // Start video recording before tests begin
        /*recorder = new ATUTestRecorder(
            "videos/", // Folder to save videos
            "TestVideo_" + System.currentTimeMillis(), // Unique video name
            false // Audio recording disabled
        );
        recorder.start(); // Start recording*/

    }

    @AfterMethod
    public void handleFailure(ITestResult result) {
        // Capture screenshot if test fails
        if (result.getStatus() == ITestResult.FAILURE) {
            captureScreenshot(result.getName());
        }
    }

    @AfterClass
    public void tearDown() throws Exception {
        // Stop video recording after tests finish
        //recorder.stop();

        // Quit driver if TestContext was initialized in this class
        if (testContext != null && testContext.getDriver() != null) {
            testContext.quitDriver();
        }
    }

    // Screenshot capture method (will need to be updated to get driver from TestContext)
    protected void captureScreenshot(String testName) {
        WebDriver driver = testContext.getDriver();
        if (driver instanceof TakesScreenshot) {
            String screenshotPath = ConfigReader.get("screenshotPath");
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            try {
                Files.copy(src.toPath(), Paths.get(screenshotPath + testName + ".png"));
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
