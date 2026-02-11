package stepdefinition;

import base.TestBase;
import base.ExtentReport.ExtentManager;    // ✅ CORRECT maintenant

import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class Hooks {

    public static ExtentTest scenarioTest;
    private static ExtentReports extentReport;

    @Before
    public void beforeScenario(Scenario scenario) {

        TestBase.setUp();

        extentReport = ExtentManager.getInstance();  // ✅

        scenarioTest = extentReport.createTest(scenario.getName());
    }

    @After
    public void afterScenario(Scenario scenario) {

        try {

            if (scenario.isFailed()) {
                String screenshotPath = TestBase.captureScreenshot(scenario.getName());

                scenarioTest.fail("Scenario Failed",
                        MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());

            } else {
                scenarioTest.pass("Scenario Passed");
            }

        } catch (Exception e) {
            scenarioTest.fail("Error in afterScenario: " + e.getMessage());
        }

        extentReport.flush();
        TestBase.tearDown();
    }
}
