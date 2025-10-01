package TestCases;

import pages.SettingsScreenPage;
import utilities.ExtentReportsManager;

import org.testng.ITestResult;
import org.testng.annotations.*;
import org.testng.asserts.SoftAssert;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

public class SettingsScreenTest extends SettingsScreenPage {
	public static ExtentReports extent;
	public static ExtentTest test;
	SoftAssert softAssert = new SoftAssert();

	@BeforeSuite
	public void setupExtentReports() {
		extent = ExtentReportsManager.getExtentReports();
	}

	@Test(priority = 1)
	public void VerifySettingsScreenElements() throws Exception {
		test = extent.createTest("📋 Verify Membership Details Cell on Home Screen");
		try {
			ButtonClick(SettingsButton);
			Thread.sleep(3000);
			verifyElementText(title, "Settings", "Title", softAssert);
			verifyElementText(UserName, "iOS iphone 12pro", "UserName", softAssert);
			verifyElementText(ConfigurationsLabel, "Configurations", "ConfigurationsLabel", softAssert);
			verifyElementText(EmergencyContactLabel, "Emergency Contact", "EmergencyContactLabel", softAssert);
			verifyElementText(ChangePasswordLabel, "Change Password", "ChangePasswordLabel", softAssert);
			verifyElementText(LocationSharingLabel, "Location Sharing", "LocationSharingLabel", softAssert);
			verifyElementText(UnitPreferencesLabel, "Unit Preferences", "UnitPreferencesLabel", softAssert);
			verifyElementText(HelpLabelHeading, "Help", "HelpLabelHeading", softAssert);
			verifyElementText(PoliciesAgreementsLabel, "Policies and Agreements", "PoliciesAgreementsLabel",
					softAssert);
			verifyElementText(WalkthroughLabel, "App Feature Walkthrough", "WalkthroughLabel", softAssert);
			verifyElementText(HelpLabel, "Help", "HelpLabel", softAssert);
			verifyElementText(VersionLabel, "Version", "VersionLabel", softAssert);
			verifyElementText(LogoutLabel, "Log Out", "LogoutLabel", softAssert);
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
