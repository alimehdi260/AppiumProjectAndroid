package TestCases;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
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

import io.github.cdimascio.dotenv.Dotenv;
import pages.TCPRhomeScreenPage;
import utilities.ExtentReportsManager;

public class TCPRhomeScreenTest extends TCPRhomeScreenPage{
	public static ExtentReports extent;
    public static ExtentTest test;
	Dotenv dotenv = Dotenv.load();

    SoftAssert softAssert = new SoftAssert();

    @BeforeSuite
    public void setupExtentReports() {
        extent = ExtentReportsManager.getExtentReports();
    }
    
	 @Test(priority = 1)
	    public void UpdatedProfile() throws Exception {
	        test = extent.createTest("📋 Verify switching normal membership to TCPR membership home Screen");

	        try {
	        		
	        		ButtonClick(SettingsButton);
	        		ButtonClick(SwitchMembership);  
	        		ButtonClick(SelectTCPR);
	        		
	        		
	        		ButtonClick(CountineButton);
	        		Thread.sleep(20000);
	        		

	        	
	        } catch (AssertionError ae) {
	            test.fail("❌ Verification failed: " + ae.getMessage());
	            throw ae;
	        } catch (Exception e) {
	            test.fail("❌ Test execution failed due to exception: " + e.getMessage());
	            throw e;
	        }
	    
	   }
	 
	 @Test(priority = 2)
	    public void TCPRHomeScreenTestCases() throws Exception {
	        test = extent.createTest("📋 Verify All Elements on TCPR Home Screen");

	        try {
	        	 try {
	        	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        			 if(wait.until(ExpectedConditions.visibilityOfElementLocated(SkipButton)).isDisplayed())
        				 ButtonClick(SkipButton);
        		 }
        	    	
        		 catch (TimeoutException e) {
        			 System.out.println("⏭️ Camera permission button was not visible. Skipping click.");
        		 }
	        	 
	        	
	        	 verifyElementText(EmergencyTitle, "ER Visit Notification", "ER Visit Notification title", softAssert);
	        	 verifyElementText(EmergencyDescription, "Press and hold to activate ER Notification", "EmergencyDescription", softAssert);
	        	 verifyElementText(TCpriorityTitle, "TotalCare PRiority℠", "TCpriorityTitle", softAssert);
	        	 verifyElementText(TCpriorityDescription, "Request a consultation with a medical expert", "TCpriorityDescription", softAssert);
	        	 verifyElementText(FamilyManagementTitle, "Family Management", "FamilyManagementTitle", softAssert);
	        	 verifyElementText(FamilyManagementDescription, "Set up your family and manage their access", "FamilyManagementDescription", softAssert);
	        		
	              softAssert.assertAll(); 


	        	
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
