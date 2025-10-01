package TestCases;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import pages.MembershipDetails;
import utilities.ExtentReportsManager;

public class MembershipDetailsTest extends MembershipDetails {
    public static ExtentReports extent;
    public static ExtentTest test;
    SoftAssert softAssert = new SoftAssert();

    @BeforeSuite
    public void setupExtentReports() {
        extent = ExtentReportsManager.getExtentReports();
    }

    @Test(priority = 1)
    public void verifyMembershipDetails() {
        test = extent.createTest("📋 Verify Membership Details Cell on Home Screen");

        try {
            Assert.assertTrue(isMembershipCellLogoDsiplayed(), "❌ Membership cell logo is not displayed.");
            test.pass("✅ Membership cell logo is displayed.");

            Assert.assertEquals(membershipDetailsCellTitleText(), "Membership Details", "❌ Title text mismatch.");
            test.pass("✅ Membership title text is correct.");

            Assert.assertEquals(membershipDetailsCellDescriptionText(), "Your membership info at a glance", "❌ Description text mismatch.");
            test.pass("✅ Membership description text is correct.");

            clickMembershipDetailsCell();
            test.pass("✅ Clicked on Membership Details cell successfully.");

        } catch (AssertionError ae) {
            test.fail("❌ Assertion failed: " + ae.getMessage());
            throw ae;
        } catch (Exception e) {
            test.fail("❌ Test failed due to unexpected error: " + e.getMessage());
            throw e;
        }
    }


    @Test(priority = 2)
    public void verifyMembershipCardDetailsElements() {
        test = extent.createTest("📋 Verify All Elements on Membership Details Screen");

        try {
            //wait.until(ExpectedConditions.visibilityOfElementLocated(title));
            verifyElementDisplayed(title, "Membership screen title");
            verifyElementDisplayed(membershipName, "Membership name");
            verifyElementDisplayed(membershipDetails, "Membership details label");
            verifyElementDisplayed(membershipCard, "Membership card label");

            verifyElementDisplayed(ivHeader, "Header image");
            verifyElementDisplayed(memberName, "Member name");
            verifyElementDisplayed(membershipId, "Membership ID");
            verifyElementDisplayed(membershipType, "Membership type");
            verifyElementDisplayed(startDateTitle, "Start date title");
            verifyElementDisplayed(startDateValue, "Start date value");
            verifyElementDisplayed(endDateTitle, "End date title");
            verifyElementDisplayed(endDateValue, "End date value");

            verifyElementDisplayed(hotlineText, "Hotline label");
            verifyElementDisplayed(emergencyNumber, "Emergency number");
            verifyElementDisplayed(emergencyLabel, "Emergency label");
            verifyElementDisplayed(emergencyEmail, "Emergency email");
            verifyElementDisplayed(nonEmergencyLabel, "Non-Emergency label");
            verifyElementDisplayed(nonEmergencyEmail, "Non-Emergency email");
            verifyElementDisplayed(usTollFreeLabel, "US Toll Free label");
            verifyElementDisplayed(usTollFreeNumber, "US Toll Free number");

            test.pass("✅ All membership details elements are displayed successfully.");

        } catch (AssertionError ae) {
            test.fail("❌ Verification failed: " + ae.getMessage());
            throw ae;
        } catch (Exception e) {
            test.fail("❌ Test execution failed due to exception: " + e.getMessage());
            throw e;
        }
    }

    @Test(priority = 3)
    public void verifyMembershipCardDetailsElementsText() {
        test = extent.createTest("📋 Verify All Elements on Membership Details Screen");

        try {
            verifyElementText(title, "Membership Details", "Title", softAssert);
            verifyElementText(membershipName, "TotalCare Unlimited Family 2 Years 365 days abroad per trip Full Medical and Security", "Membership Name", softAssert);
            verifyElementText(membershipDetails, "Details", "Membership Details Label", softAssert);
            verifyElementText(membershipCard, "Membership Cards", "Membership Card Label", softAssert);

            verifyElementText(memberName, "iOS iphone 12pro", "Member Name", softAssert);  // Replace with actual expected value
            verifyElementText(membershipId, "SI31683795", "Membership ID", softAssert);  // Replace with actual
            verifyElementText(membershipType, "Medical and Security Evacuation", "Membership Type", softAssert);  // Replace with actual

            verifyElementText(startDateTitle, "Start Date", "Start Date Label", softAssert);
            verifyElementText(startDateValue, "06/23/2025", "Start Date Value", softAssert);  // Replace with actual
            verifyElementText(endDateTitle, "End Date", "End Date Label", softAssert);
            verifyElementText(endDateValue, "06/22/2027", "End Date Value", softAssert);  // Replace with actual

            verifyElementText(emergencyNumber, "+1 (617) 459-4200", "Emergency Number", softAssert);  // Replace with actual
            verifyElementText(emergencyEmail, "operations@globalrescue.com", "Emergency Email", softAssert);  // Replace with actual
            verifyElementText(nonEmergencyEmail, "memberservices@globalrescue.com", "Non-Emergency Email", softAssert);  // Replace with actual
            verifyElementText(usTollFreeNumber, "(800) 381-9754", "US Toll Free Number", softAssert);  // Replace with actual
            softAssert.assertAll();

        } catch (AssertionError ae) {
            test.fail("❌ Verification failed: " + ae.getMessage());
            throw ae;
        } catch (Exception e) {
            test.fail("❌ Test execution failed due to exception: " + e.getMessage());
            throw e;
        }

        }
    
   
    @Test(priority = 4, description = "Verify all membership details fields")
    public void verifyAllMembershipDetails() {
    	
    	test = extent.createTest("📋 Verify Membership Details");

        try {
        SoftAssert softAssert = new SoftAssert();
    	clickMembershipDetailsExpandCell();


        softAssert.assertEquals(getMembershipDetailsLabel().getText(), "Details", "Membership Details label mismatch");
        softAssert.assertEquals(getCoverageLabel().getText(), "Coverage", "Coverage label mismatch");
        softAssert.assertEquals(getCoverageValue().getText(), "Medical and Security Evacuation", "Coverage value mismatch");

        softAssert.assertEquals(getStatusLabel().getText(), "Status", "Status label mismatch");
        softAssert.assertEquals(getStatusValue().getText(), "Active", "Status value mismatch");

        softAssert.assertEquals(getPlanTypeLabel().getText(), "Plan Type", "Plan type label mismatch");
        softAssert.assertEquals(getPlanTypeValue().getText(), "Family", "Plan type value mismatch");

        softAssert.assertEquals(getTermLabel().getText(), "Term", "Term label mismatch");
        softAssert.assertEquals(getTermValue().getText(), "2 Years", "Term value mismatch");

        softAssert.assertEquals(getConsultsLabel().getText(), "Consults", "Consults label mismatch");
        softAssert.assertEquals(getConsultsValue().getText(), "Unlimited Included, 7 Used", "Consults value mismatch");

        softAssert.assertEquals(getStartDateLabel().getText(), "Start Date", "Start date label mismatch");
        softAssert.assertEquals(getStartDateValue().getText(), "06/23/2025", "Start date value mismatch");

        softAssert.assertEquals(getEndDateLabel().getText(), "End Date", "End date label mismatch");
        softAssert.assertEquals(getEndDateValue().getText(), "06/22/2027", "End date value mismatch");

        softAssert.assertEquals(getAddressLabel().getText(), "Residence Address", "Address label mismatch");
        softAssert.assertEquals(getAddressValue().getText(), "bahria, town, Islamabad, Islamabad Capital Territory, Pakistan", "Address value mismatch");

        softAssert.assertTrue(getShareCardButton().isDisplayed(), "Share Card button is not visible");

        softAssert.assertAll();
        clickBackButton();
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
