package TestCases;
import pages.EmergencyContact;
import base.BaseSetup;
import io.appium.java_client.android.AndroidDriver;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import java.time.Duration;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import pages.MembershipDetails;
import utilities.ExtentReportsManager;
public class EmergencyContactTest extends EmergencyContact{
	 
	public static ExtentReports extent;
	public static ExtentTest test;
	SoftAssert softAssert = new SoftAssert();

	 @BeforeSuite
	 public void setupExtentReports() {
	        extent = ExtentReportsManager.getExtentReports();
	    }
	 

  @Test(priority=1)
	public void EmergencyContact() {
		test = extent.createTest("📋 Verify Navigation from Home Screen to Emergency Contact");
		try{
			
			EContactButtonClick();
			
			Assert.assertEquals("Emergency Contact", EmergencyContactTtitle());
            test.pass("✅ Navigation from Home Screen to Emergency Contact completed successfully.");
            
            EditButtonClick();
            

			
		} catch (AssertionError ae) {
            test.fail("❌ Assertion failed: " + ae.getMessage());
            throw ae;
        } catch (Exception e) {
            test.fail("❌ Test failed due to unexpected error: " + e.getMessage());
            throw e;
        }
	}
	@Test(priority = 2)
    public void verifyEditScreenElements() {
        test = extent.createTest("📋 Verify All Elements on Emergency Contact Update Screen");

        try {
    		wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            wait.until(ExpectedConditions.visibilityOfElementLocated(title));
        	//Thread.sleep(3000);  
        	verifyElementText(title, "Update Emergency Contact","Update Emergency Contact", softAssert);
        	verifyElementText(FirstName, "First Name *","FirstName", softAssert);
        	verifyElementText(LastName, "Last Name *","Last Name", softAssert);
            verifyElementText(RelationShip, "Relationship", "Relationship", softAssert);
            verifyElementText(Email, "Email", "Email", softAssert);
            verifyElementText(Phone, "Primary Phone *", "Primary Phone", softAssert);
            verifyElementText(MobilePhone, "Mobile Phone", "Mobile Phone", softAssert);

            softAssert.assertAll(); 

            test.pass("✅ All Elements on Emergency Contact Update Screen are displayed successfully.");

        } catch (AssertionError ae) {
            test.fail("❌ Verification failed: " + ae.getMessage());
            throw ae;
        } catch (Exception e) {
            test.fail("❌ Test execution failed due to exception: " + e.getMessage());
            throw e;
        }
    }
	
	@Test(priority = 3)
	public void verifyWriteAllDetails() {
        test = extent.createTest("📋 Fill all details to update contact");

        try {
    		driver.findElement(FirstNameTextField).sendKeys("Abdur");
    		driver.findElement(LastNameTextField).sendKeys("Rahman");
    		driver.findElement(EmailTextField).sendKeys("mayyaz@globalrescue.com");
    		driver.findElement(PrimaryPhoneTextField).sendKeys("3241091022");
    		driver.findElement(MobilePhoneTextField).sendKeys("2312312312");
    		driver.findElement(UpdateButton).click();


            test.pass("✅ All details to update contact are written successfully.");

        } catch (AssertionError ae) {
            test.fail("❌ Verification failed: " + ae.getMessage());
            throw ae;
        } catch (Exception e) {
            test.fail("❌ Test execution failed due to exception: " + e.getMessage());
            throw e;
        }
    }
	@Test(priority = 4)
    public void verifyUpdatedContactDetails() {
        test = extent.createTest("📋 Verify All Updated Elements on Emergency contact view screen");

        try {
    		wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            wait.until(ExpectedConditions.visibilityOfElementLocated(title));

            verifyElementText(SuccessMessage, "Emergency contact updated successfully.","Success Message", softAssert);
        	verifyElementText(EmergencyContactUpdatedName, "Abdur Rahman","Emergency Contact Updated Name", softAssert);
        	verifyElementText(UpdatedEmail, "mayyaz@globalrescue.com","Last Name", softAssert);
        	      	
            verifyElementText(RelationshipLabel, "Relationship", "Relationship Label", softAssert);
            verifyElementText(Email, "Email", "Email Label", softAssert);
            verifyElementText(PrimaryPhoneLabel, "Primary Phone", "Primary Phone Label", softAssert);
            verifyElementText(MobilePhoneLabel, "Mobile Phone", "Mobile Phone Label", softAssert);
            
            verifyElementText(EmailValue, "mayyaz@globalrescue.com","Email Value", softAssert);
        	verifyElementText(RelationshipValue, "Parent","Relationship Value", softAssert);
        	verifyElementText(PhoneValue, "(+92) 3241091022","Primary Phone Value", softAssert);
        	verifyElementText(MobilePhoneValue, "(+1) 2312312312","Mobile Phone Value", softAssert);
        	
        	BackButtonClick();
        	
            softAssert.assertAll(); 

            test.pass("✅ All Updated Elements on Emergency contact view screen elements are displayed successfully.");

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
