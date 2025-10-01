package TestCases;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import pages.ReleaseFormsPage;
import utilities.ExtentReportsManager;

public class ReleaseFormsTests extends ReleaseFormsPage{
	public static ExtentReports extent;
    public static ExtentTest test;
    SoftAssert softAssert = new SoftAssert();

    @BeforeSuite
    public void setupExtentReports() {
        extent = ExtentReportsManager.getExtentReports();
    }

	@Test(priority = 1)
    public void verifyReleaseFormsElements() {
        test = extent.createTest("📋 Verify All Elements on Release Forms Screen");

        try {
          //  wait.until(ExpectedConditions.visibilityOfElementLocated(ReleaseFormstitle));
            verifyElementText(ReleaseFormstitle, "Release Forms", "Release Forms", softAssert);
            verifyElementText(ReleaseFormsDescription, "E-sign your medical records and release forms", "Description", softAssert);
            ButtonClick(ReleaseFormstitle);
            softAssert.assertAll(); 

           
            test.pass("✅ All Release Forms elements are displayed successfully.");

        } catch (AssertionError ae) {
            test.fail("❌ Verification failed: " + ae.getMessage());
            throw ae;
        } catch (Exception e) {
            test.fail("❌ Test execution failed due to exception: " + e.getMessage());
            throw e;
        }
    }
	@Test(priority = 2)
	public void verifyReleaseFormsDetailsElements() throws InterruptedException {
	    test = extent.createTest("📋 Verify All Elements on Release Forms Screen");

	    try {
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	        // Try to click "Use Another Account" if visible
	        try {
	            WebElement useAnotherAccountBtn = wait.until(ExpectedConditions.visibilityOfElementLocated(UseAnotherAccount));
	            useAnotherAccountBtn.click();
	            test.info("Clicked 'Use Another Account' button.");
	        } catch (TimeoutException te) {
	            test.info("'Use Another Account' button not visible, skipping.");
	        }

	        // Try to click "Got It" if visible
	        try {
	            WebElement gotItBtn = wait.until(ExpectedConditions.visibilityOfElementLocated(GotIt));
	            gotItBtn.click();
	            test.info("Clicked 'Got It' button.");
	        } catch (TimeoutException te) {
	            test.info("'Got It' button not visible, skipping.");
	        }
	        
            verifyElementText(Urltitle, "Release Forms | Release Forms", "Url Title", softAssert);
            ButtonClick(CloseIcon);

	        test.pass("✅ All Release Forms details elements are displayed successfully.");

	    } catch (AssertionError ae) {
	        test.fail("❌ Verification failed: " + ae.getMessage());
	        throw ae;
	    } catch (Exception e) {
	        test.fail("❌ Test execution failed due to exception: " + e.getMessage());
	        throw e;
	    }
	}

	 @AfterMethod
	    public void afterMethod(ITestResult result) {
	        // Capture test status
	        if (result.getStatus() == ITestResult.SUCCESS) {
	            test.pass(result.getName() + " passed.");
	        } else if (result.getStatus() == ITestResult.FAILURE) {
	            test.fail(result.getThrowable());
	        } else if (result.getStatus() == ITestResult.SKIP) {
	            test.skip(result.getName() + " skipped.");
	        }
	        extent.flush();  // Ensure the report is updated after each test
	    }
	    

	    @AfterSuite
	    public void tearDownExtentReports() {
	        if (extent != null) {
	            extent.flush(); // Write the report to file
	        }
	    }

}
