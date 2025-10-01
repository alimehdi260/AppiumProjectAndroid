package TestCases;

import org.openqa.selenium.By;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import pages.ChangePasswordANDUnitPreferencesPage;
import utilities.ExtentReportsManager;

public class ChangePasswordANDUnitPreferencesTest extends ChangePasswordANDUnitPreferencesPage {
	public static ExtentReports extent;
	public static ExtentTest test;
	SoftAssert softAssert = new SoftAssert();

	@BeforeSuite
	public void setupExtentReports() {
		extent = ExtentReportsManager.getExtentReports();
	}

	@Test(priority = 1)
	public void ChangePasswordANDUnitPreferencesVerify() throws Exception {
		test = extent.createTest("📋 Verify Membership Details Cell on Home Screen");
		try {
			ButtonClick(ChangePasswordButton);
			Thread.sleep(2000);
			verifyElementText(ChangePasswordTitle, "Change Password", "Change Password", softAssert);
			verifyElementText(CurrentPasswordLabel, "Current Password", "Current Password", softAssert);
			verifyElementText(CurrentPasswordTextFeild, "Enter current password", "CurrentPasswordTextFeild",
					softAssert);
			verifyElementText(NewPasswordLabel, "New Password", "New Password", softAssert);
			verifyElementText(NewPasswordTextFeild, "Enter new password", "NewPasswordTextFeild", softAssert);
			verifyElementText(ConfirmPasswordLabel, "Confirm Password", "ConfirmPasswordLabel", softAssert);
			verifyElementText(ConfirmPasswordTextFeild, "Confirm new password", "ConfirmPasswordTextFeild", softAssert);
			verifyElementText(CancelButton, "Cancel", "Cancel Button", softAssert);
			verifyElementText(UpdateButton, "Update", "UpdateButton", softAssert);

			softAssert.assertAll();

		} catch (AssertionError ae) {
			test.fail("❌ Assertion failed: " + ae.getMessage());
			throw ae;
		} catch (Exception e) {
			test.fail("❌ Test failed due to unexpected error: " + e.getMessage());
			throw e;
		}
	}

	@Test(priority = 2)
	public void ChangePasswordVerify() throws Exception {
		test = extent.createTest("📋 Verify Membership Details Cell on Home Screen");
		try {
			Thread.sleep(1000);

			ButtonClick(CancelButton);
			Thread.sleep(1000);

			ButtonClick(ChangePasswordButton);
			Thread.sleep(1000);

			writeText(CurrentPasswordTextFeild, "Gridtest1");
			writeText(NewPasswordTextFeild, "GR911m31");
			writeText(ConfirmPasswordTextFeild, "GR911m31");

			Thread.sleep(1000);

			ButtonClick(UpdateButton);

			Thread.sleep(5000);

			verifyElementText(SuccessMessage, "Your password has been changed successfully.", "Success Message",
					softAssert);
			
			test.pass("Password Changed successfully");

			Thread.sleep(1000);

			ButtonClick(ChangePasswordButton);
			Thread.sleep(1000);

			writeText(CurrentPasswordTextFeild, "GR911m31");
			writeText(NewPasswordTextFeild, "Gridtest1");
			writeText(ConfirmPasswordTextFeild, "Gridtest1");

			Thread.sleep(1000);

			ButtonClick(UpdateButton);

			Thread.sleep(5000);
			softAssert.assertAll();

		} catch (AssertionError ae) {
			test.fail("❌ Assertion failed: " + ae.getMessage());
			throw ae;
		} catch (Exception e) {
			test.fail("❌ Test failed due to unexpected error: " + e.getMessage());
			throw e;
		}
	}
	
	@Test(priority = 3)
	public void UnitPreferencesVerify() throws Exception {
		test = extent.createTest("📋 Verify Membership Details Cell on Home Screen");
		try {
			
			ButtonClick(UnitPreferenceButton);
			
			Thread.sleep(1000);

			verifyElementText(UnitPreferenceTitle, "Unit Preferences", "Unit Preferences", softAssert);
			verifyElementText(DistanceScaleLabel, "Distance Scale", "DistanceScaleButton", softAssert);
			ButtonClick(MilesLabel);
			verifyElementText(MilesLabel, "Miles", "Miles Label", softAssert);
			verifyElementText(KilometersLabel, "Kilometers", "Kilometers", softAssert);

			ButtonClick(KilometersLabel);
			ButtonClick(KilometersLabel);

			ButtonClick(MilesLabel);
			Thread.sleep(3000);

			ButtonClick(BackButton);
			Thread.sleep(3000);


			softAssert.assertAll();

		} catch (AssertionError ae) {
			test.fail("❌ Assertion failed: " + ae.getMessage());
			throw ae;
		} catch (Exception e) {
			test.fail("❌ Test failed due to unexpected error: " + e.getMessage());
			throw e;
		}
	}
	@Test(priority = 4)
	public void SwitchMembershipToVerifyLocationSharing() throws Exception {
		test = extent.createTest("📋 Verify Membership Details Cell on Home Screen");
		try {
			
			ButtonClick(switchMembershipButton);
			ButtonClick(selectFamilyMembership);
			ButtonClick(ContinueButton);
			Thread.sleep(10000);

			ButtonClick(SettingsButton);
			ChangePasswordANDUnitPreferencesVerify();
			ChangePasswordVerify();
			UnitPreferencesVerify();
			
			Thread.sleep(2000);
			ButtonClick(LocationSharingButton);

			verifyElementText(LocationSharingTitle, "Location Sharing", "LocationSharingTitle", softAssert);
			verifyElementText(LocationSharingLabel, "Location Sharing", "LocationSharingLabel", softAssert);
			verifyElementText(LocationSharingDescription, "This setting applies to all app features except automatic location sharing during an active emergency.", "LocationSharingDescription", softAssert);
			verifyElementText(ErrorMessageText, "Global Rescue needs location permission to be set to 'Always' to keep your shared location up to date.", "ErrorMessageText", softAssert);

			verifyElementText(TrackingModeLabel, "Tracking Mode", "TrackingModeLabel", softAssert);

			verifyElementText(UltraLightLabel, "Ultra Light", "UltraLightLabel", softAssert);
			verifyElementText(BalancedLabel, "Balanced", "BalancedLabel", softAssert);
			verifyElementText(HighAccuracyLabel, "High Accuracy", "HighAccuracyLabel", softAssert);
			verifyElementText(BatteryUsageLabel, "Battery Usage", "BatteryUsageLabel", softAssert);
			
			verifyElementText(AccuracyLabel, "Accuracy", "AccuracyLabel", softAssert);
			verifyElementText(ModerateBatteryUsageLabel, "Medium (Moderate battery usage)", "ModerateBatteryUsageLabel", softAssert);
			verifyElementText(FrequentLocationUpdatesLabel, "Medium (Frequent location updates)", "FrequentLocationUpdatesLabel", softAssert);
			
			Thread.sleep(5000);

			ButtonClick(RadioButton1);

			verifyElementText(ModerateBatteryUsageLabel2, "Low (Conserves battery)", "ModerateBatteryUsageLabel2", softAssert);
			verifyElementText(FrequentLocationUpdatesLabel2, "Low (Infrequent location updates)", "FrequentLocationUpdatesLabel", softAssert);
			Thread.sleep(5000);

			ButtonClick(RadioButton3);

			verifyElementText(ModerateBatteryUsageLabel3, "High (May drain battery faster)", "ModerateBatteryUsageLabel3", softAssert);
			verifyElementText(FrequentLocationUpdatesLabel3, "High (Very frequent location updates)", "FrequentLocationUpdatesLabel3", softAssert);
			
			ButtonClick(RadioButton2);
			
		

		ButtonClick(BackButton3);
			Thread.sleep(3000);

			ButtonClick(BackButton2);



			softAssert.assertAll();

		} catch (AssertionError ae) {
			test.fail("❌ Assertion failed: " + ae.getMessage());
			throw ae;
		} catch (Exception e) {
			test.fail("❌ Test failed due to unexpected error: " + e.getMessage());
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
		extent.flush(); // Ensure the report is updated after each test
	}

	@AfterSuite
	public void tearDownExtentReports() {
		if (extent != null) {
			extent.flush(); // Write the report to file
		}
	}

}
