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

import pages.ProfilePage;
import utilities.ExtentReportsManager;

public class ProfileTests extends ProfilePage{
	public static ExtentReports extent;
    public static ExtentTest test;
    SoftAssert softAssert = new SoftAssert();

    @BeforeSuite
    public void setupExtentReports() {
        extent = ExtentReportsManager.getExtentReports();
    }

    @Test(priority = 1)
    public void verifyUpdateUserProfileElements() throws Exception {
        test = extent.createTest("📋 Verify All Elements on Update user Profile Screen");

        try {
        	 ButtonClick(SettingsButton);
        	 ButtonClick(ProfileButton);
        	 ButtonClick(EditButton);

        	 Thread.sleep(20000);
        	 verifyElementText(UpdateProfileTitle, "Update Profile", "Update Profile title", softAssert);
        	 verifyElementText(ChangeImageButton, "Change", "Change Image Button", softAssert);
        	 verifyElementText(RemoveImageButton, "Remove", "Remove Image Button", softAssert);
        	 verifyElementText(PersonalInformationLabel, "Personal Information", "Personal Information", softAssert);
        	 verifyElementText(FirstNameLabel, "First Name *", "FirstName", softAssert);
        	 verifyElementText(FirstNameTextFeild, "iOS", "First Name Text Feild", softAssert);
        	 verifyElementText(LastNameLabel, "Last Name *", "Last Name Label", softAssert);
        	 verifyElementText(LastNameTextFeild, "iphone 12pro", "Last Name Text Feild", softAssert);
        	 verifyElementText(DOBLabel, "Date of Birth *", "Date of Birth", softAssert);
        	 verifyElementText(DOBTextFeild, "12/31/2001", "DOB Text Feild", softAssert);
        	 verifyElementText(GenderLabel, "Gender *", "Gender Label", softAssert);
        	 verifyElementText(MaleGenderLabel, "Male", "Male Gender Label", softAssert);
        	 verifyElementText(FemaleGenderLabel, "Female", "Female Gender Label", softAssert);
        	 verifyElementText(EmailLabel, "Email Address", "Email Address", softAssert);
        	 verifyElementText(EmailTextFeild, "iphone12pro@user.test", "", softAssert);
        	 verifyElementText(PhoneLabel, "Phone Number", "PhoneLabel", softAssert);
        	 verifyElementText(PhoneTextFeild, "2312312312", "PhoneTextFeild", softAssert);
        	 verifyElementText(PhoneCountryFlag, "", "PhoneCountryFlag", softAssert);
        	 verifyElementText(PhoneCountryCode, "+1", "", softAssert);
        	 verifyElementText(SatellitPhoneLabel, "Satellite Phone Number", "Satellite Phone Number", softAssert);
        	 verifyElementText(SatellitPhoneCountryCode, "+870", "Satellite Phone Number Code", softAssert);
        	 verifyElementText(SatellitPhoneLabelText, "456789", "SatellitPhoneLabelText", softAssert);
        	 verifyElementText(MailingAddressLabel, "Mailing Address", "", softAssert);
        	 
        	 verifyElementText(AddressLine1Label, "Address Line 1", "Address Line 1", softAssert);
        	 verifyElementText(AddressLine1TextFeild, "Phase 3", "AddressLine1TextFeild", softAssert);
        	 swipeDown();

        	 verifyElementText(AddressLine2Label, "Address Line 2", "Address Line 2", softAssert);
        	 verifyElementText(AddressLine2TextFeild, "Bahria Town", "AddressLine2TextFeild", softAssert);
        	 verifyElementText(CityStateCountry, "City, State, Country", "City, State, Country", softAssert);
        	 verifyElementText(CityStateCountryTextFiled1, "Vancouver, British Columbia, Canada", "", softAssert);
        	 verifyElementText(ZipCodeLabel, "Zip Code", "Zip Code", softAssert);
        	 verifyElementText(ZipCodeTextFeild, "A3B 3G1", "ZipCodeTextFeild", softAssert);
        	 verifyElementText(UpdateButton, "Update", "UpdateButton", softAssert);
        	 
             softAssert.assertAll(); 

            test.pass("✅ All membership details elements are displayed successfully.");

        } catch (AssertionError ae) {
            test.fail("❌ Verification failed: " + ae.getMessage());
            throw ae;
        } catch (Exception e) {
            test.fail("❌ Test execution failed due to exception: " + e.getMessage());
            throw e;
        }
    }
    
    @Test(priority = 2)
    public void FillAllDetailsOnProfile() throws Exception {
        test = extent.createTest("📋 Verify All Elements on Membership Details Screen");

        try {

        		writeText(PhoneTextFeild, "2312312312");
        		writeText(SatellitPhoneLabelText, "456789");
        		writeText(AddressLine1TextFeild, "Phase 3");
        		writeText(AddressLine2TextFeild, "Bahria Town");
        		writeText(CityStateCountryTextFiled1, "Vancouver, British Columbia, Canada");
        		writeText(PhoneTextFeild, "2312312312");
        		writeText(PhoneTextFeild, "2312312312");
        		
        		swipeUp();
        		
        		
        		ButtonClick(ChangeImageButton);
        		ButtonClick(CameraButton);
        		 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        		 try {
        			 if(wait.until(ExpectedConditions.visibilityOfElementLocated(CameraPermissionButton)).isDisplayed())
        				 ButtonClick(CameraPermissionButton);
        		 }
        	    	
        		 catch (TimeoutException e) {
        			 System.out.println("⏭️ Camera permission button was not visible. Skipping click.");
        		 }
        		
        	    ButtonClick(ShutterButton);
        		ButtonClick(DoneButton);
        		ButtonClick(CropButton);
           		ButtonClick(UpdateButton);
        		
                softAssert.assertAll(); 

        	
        	
        } catch (AssertionError ae) {
            test.fail("❌ Verification failed: " + ae.getMessage());
            throw ae;
        } catch (Exception e) {
            test.fail("❌ Test execution failed due to exception: " + e.getMessage());
            throw e;
        }
    
   }
    
    @Test(priority = 3)
    public void UpdatedProfile() throws Exception {
        test = extent.createTest("📋 Verify All Elements on Membership Details Screen");

        try {
        		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        		wait.until(ExpectedConditions.visibilityOfElementLocated(SuccessMessage));

   	 			verifyElementText(SuccessMessage, "Your profile has been updated successfully.", "SuccessMessage", softAssert);
   	 			verifyElementText(UserName, "iOS iphone 12pro", "UserName", softAssert);
   	 			verifyElementText(UserEmail, "iphone12pro@user.test", "UserEmail", softAssert);
   	 			verifyElementText(PersonalDetailsLabel, "Personal Details", "PersonalDetailsLabel", softAssert);
   	 			verifyElementText(PhoneUpdatedLabel, "Phone", "PhoneLabel", softAssert);
   	 			verifyElementText(SatellitePhoneLabel, "Satellite Phone", "Satellite Phone", softAssert);
   	 			verifyElementText(DOBupdatedLabel, "Date of Birth", "Date of Birth", softAssert);
   	 			verifyElementText(RelationShipLabel, "Relation", "RelationShipLabel", softAssert);
   	 			verifyElementText(GenderUpdateLabel, "Gender", "GenderUpdateLabel", softAssert);
   	 			verifyElementText(MailingAddress, "Mailing Address", "MailingAddress", softAssert);
   	 			
   	 			verifyElementText(PhoneNumberValue, "(+1) 2312312312", "PhoneNumberValue", softAssert);
   	 			verifyElementText(SatellitePhoneNumberValue, "SatellitePhoneNumberValue", "SatellitePhoneNumberValue", softAssert);
   	 			verifyElementText(DobValue, "12/31/2001", "DobValue", softAssert);
   	 			verifyElementText(RelationShipValue, "Primary", "RelationShipValue", softAssert);
   	 			verifyElementText(GenderValue, "Male", "GenderValue", softAssert);

   	 			verifyElementText(AddressValue, "Phase 3, Bahria Town, Vancouver, British Columbia, A3B 3G1, Canada", "AddressValue", softAssert);

   	 			verifyElementText(UpdateProfileTitle, "Profile", "Title of Page", softAssert);
      		    
   	 			Thread.sleep(3000);
        	    ButtonClick(BackButton);
        		ButtonClick(BackButton);  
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
