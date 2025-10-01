package TestCases;

import java.time.Duration;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Set;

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

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import pages.TCPRiorityPage;
import utilities.ExtentReportsManager;

public class TCPRiorityTest extends TCPRiorityPage {
	public static ExtentReports extent;
	public static ExtentTest test;

	SoftAssert softAssert = new SoftAssert();

	@BeforeSuite
	public void setupExtentReports() {
		extent = ExtentReportsManager.getExtentReports();
	}

	@Test(priority = 1)
	public void NavigateToTCPriorityAndVerifyCarousel() throws Exception {
		test = extent.createTest("📋 Navigate To TCPriority And Verify Carousel");

		// Carousel slides expected values (Title + Description)
		String[][] expectedSlides = { { "Hospital Visits",
				"Select ‘Hospital Visit’ while filling the form to request an appointment for a hospital visit. We’ll review and schedule your visit." },
				{ "Hospital Visits",
						"You can view your request’s status below. Be sure to reach the hospital on time." },
				{ "Telemed Consults",
						"Select ‘Online Consult’ while filling the form to request a telemed consult. We’ll review and schedule your call." },
				{ "Telemed Consults",
						"You can view your request’s status below. Tap 'Join’ at the scheduled time to start your Zoom call." },
				{ "TotalCare PRiority℠ Consults",
						"Tap ‘Request a Consult’ to initiate a new hospital visit or telemed consult request with a medical expert." } };

		// Locators (Replace with correct IDs)
		By titleLocator = By.id("com.globalrescue.consumer:id/tvTotalCareHeading");
		By descLocator = By.id("com.globalrescue.consumer:id/tvTotalCareDescription");

		try {
			ButtonClick(TCPRcell);
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
			wait.until(ExpectedConditions.visibilityOfElementLocated(descLocator));

			for (int i = 0; i < expectedSlides.length; i++) {
				Thread.sleep(5000); // Wait for each slide

				// Verify Title
				verifyElementText(titleLocator, expectedSlides[i][0], "Slide " + (i + 1) + " Title", softAssert);

				// Verify Description
				verifyElementText(descLocator, expectedSlides[i][1], "Slide " + (i + 1) + " Description", softAssert);
			}

			softAssert.assertAll();
		} catch (AssertionError ae) {
			test.fail("❌ Slide verification failed: " + ae.getMessage());
			throw ae;
		} catch (Exception e) {
			test.fail("❌ Test execution failed: " + e.getMessage());
			throw e;
		}

	}

	@Test(priority = 2)
	public void TCPRiorityTabElements() throws Exception {
		test = extent.createTest("📋 Verify All Elements on TCPR Screen");

		try {

			verifyElementText(TCPRscreenTitle, "TotalCare PRiority℠", "TCPRscreenTitle", softAssert);

			try {
				WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

				if (wait.until(ExpectedConditions.visibilityOfElementLocated(EmptyScreenLogo)).isDisplayed())
					verifyElementText(EmptyScreenLogo, "", "EmptyScreenLogo", softAssert);

			}

			catch (TimeoutException e) {
				System.out.println(e);
			}
			ButtonClick(RequestConsultButton);

			try {
				WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

				if (wait.until(ExpectedConditions.visibilityOfElementLocated(UserSelect)).isDisplayed())
					ButtonClick(UserSelect);

			}

			catch (TimeoutException e) {
				System.out.println("");
			}

			verifyElementText(EmergencyPopUpTitle, "Emergency Confirmation", "EmergencyPopUpTitle", softAssert);
			verifyElementText(EmergencyPopUpDescription,
					"This is not an emergency service. If it is a medical emergency, contact local emergency services immediately.",
					"EmergencyPopUpDescription", softAssert);
			ButtonClick(ContinueButton);
			Thread.sleep(7000);
			ButtonClick(OnlineConsultButton);

			Thread.sleep(7000);

			ButtonClick(locationButton);
			clickOnMedicalReason();
			Thread.sleep(3000);

			selectOnMedicalReason();
			Thread.sleep(2000);

			clickeMedicalConcern();
			Thread.sleep(1000);
			writeMedicalConcern();
			Thread.sleep(1000);
			writeMedicalConcern();
			Thread.sleep(1000);
			writeMedicalConcern();
			Thread.sleep(1000);
			writeMedicalConcern();
			Thread.sleep(1000);
			writeMedicalConcern();
			Thread.sleep(1000);
			writeMedicalConcern();
			Thread.sleep(1000);
			clickBackButton();
			Thread.sleep(2000);
			SwipeUp();
			Thread.sleep(2000);

			SwipeUp();
			Thread.sleep(2000);

			ClickOnNoAll();
			Thread.sleep(2000);

			ClickOnSubmitButton();
			Thread.sleep(2000);
			softAssert.assertAll();

			int i = 0;
			while (i <14) {
				SwipeUpPopUP();
				i++;
			}

			Thread.sleep(2000);
			AgreeANDContinue();
			Thread.sleep(2000);

			i = 0;
			while (i < 12) {
				SwipeUpPopUP2();
				i++;
			}

			Thread.sleep(2000);
			AgreeANDContinue();
			Thread.sleep(40000);

			ButtonClick(CloseButton);
			Thread.sleep(4000);
			SwipeDown();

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
	public void TCPRiorityConsultVerify() throws Exception {
		test = extent.createTest("📋 Verify Booked consult is displaying on TCPR Screen");

		try {
			Thread.sleep(10000);
			String timeText = driver.findElement(By.id("com.globalrescue.consumer:id/tv_user_desc")).getText();
			System.out.println("Extracted Time: " + timeText);

			// Step 2: Parse UI time
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMM dd, yyyy hh:mm a z", Locale.US);
			ZonedDateTime requestedTime = ZonedDateTime.parse(timeText, formatter);

			// Step 3: Get current EDT time
			ZonedDateTime nowEDT = ZonedDateTime.now(ZoneId.of("America/New_York"));

			// Step 4: Compare time difference
			long diffInMinutes = Math.abs(Duration.between(requestedTime, nowEDT).toMinutes());

			if (diffInMinutes <= 5) {
				System.out.println("✔ Time is within 5-minute margin.");
				test.pass("✔ Consult booked time is within 5-minute margin.");
			} else {
				System.out.println("❌ Time mismatch. Difference: " + diffInMinutes + " minutes.");
				test.fail("❌ Consult not booked");

			}

			verifyElementText(ConsultStatusLabel, "PENDING", "ConsultStatusLabel", softAssert);
			verifyElementText(UserName, "iphone 12pro, iOS", "UserName", softAssert);
			verifyElementText(ConsultType, "Telemed Consult", "ConsultType", softAssert);
			verifyElementText(TimeStatusLabel, "Requested:", "TimeStatusLabel", softAssert);
			verifyElementText(ConsultStatusLabel, "PENDING", "ConsultStatusLabel", softAssert);
			softAssert.assertAll();

			Thread.sleep(5000);

		} catch (AssertionError ae) {
			test.fail("❌ Verification failed: " + ae.getMessage());
			throw ae;
		} catch (Exception e) {
			test.fail("❌ Test execution failed due to exception: " + e.getMessage());
			throw e;
		}

	}

	@Test(priority = 4)
	public void BookPhysicalConsult() throws Exception {
		test = extent.createTest("📋 Verify All Elements on TCPR Screen");

		try {

			ButtonClick(RequestConsultButton);

			try {
				WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

				if (wait.until(ExpectedConditions.visibilityOfElementLocated(UserSelect)).isDisplayed())
					ButtonClick(UserSelect);

			}

			catch (TimeoutException e) {
				System.out.println(e);
			}

			Thread.sleep(1000);

			ButtonClick(ContinueButton);
			Thread.sleep(10000);

			ButtonClick(HospitalVisitConsultButton);
			Thread.sleep(4000);
			ButtonClick(HospitalVisitConsultButton);

			Thread.sleep(7000);
			SwipeUp();
			Thread.sleep(2000);

			SelectTime();

			Thread.sleep(4000);

			ClickSubmitButton();
			Thread.sleep(10000);

			verifyElementText(ConfirmationTitle, "CONFIRMATION", "ConsultStatusLabel", softAssert);
			Thread.sleep(2000);

			ButtonClick(OkButton);
			Thread.sleep(2000);

			ButtonClick(CloseButton);
			Thread.sleep(4000);
			SwipeDown();

			softAssert.assertAll();

		} catch (AssertionError ae) {
			test.fail("❌ Verification failed: " + ae.getMessage());
			throw ae;
		} catch (Exception e) {
			test.fail("❌ Test execution failed due to exception: " + e.getMessage());
			throw e;
		}

	}

	@Test(priority = 5)
	public void TCPRiorityPhysicalConsultVerify() throws Exception {
		test = extent.createTest("📋 Verify Booked consult is displaying on TCPR Screen");

		try {
			Thread.sleep(10000);
			String timeText = driver.findElement(By.id("com.globalrescue.consumer:id/tv_user_desc")).getText();
			System.out.println("Extracted Time: " + timeText);

			// Step 2: Parse UI time
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMM dd, yyyy hh:mm a z", Locale.US);
			ZonedDateTime requestedTime = ZonedDateTime.parse(timeText, formatter);

			// Step 3: Get current EDT time
			ZonedDateTime nowEDT = ZonedDateTime.now(ZoneId.of("America/New_York"));

			// Step 4: Compare time difference
			long diffInMinutes = Math.abs(Duration.between(requestedTime, nowEDT).toMinutes());

			if (diffInMinutes <= 5) {
				System.out.println("✔ Time is within 5-minute margin.");
				test.pass("✔ Consult booked time is within 5-minute margin.");
			} else {
				System.out.println("❌ Time mismatch. Difference: " + diffInMinutes + " minutes.");
				test.fail("❌ Consult not booked");

			}

			verifyElementText(ConsultStatusLabel, "PENDING", "ConsultStatusLabel", softAssert);
			verifyElementText(UserName, "iphone 12pro, iOS", "UserName", softAssert);
			verifyElementText(ConsultType, "Hospital Visit", "ConsultType", softAssert);
			verifyElementText(TimeStatusLabel, "Requested:", "TimeStatusLabel", softAssert);
			verifyElementText(ConsultStatusLabel, "PENDING", "ConsultStatusLabel", softAssert);
			softAssert.assertAll();

			Thread.sleep(5000);
			ButtonClick(BackButton);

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
		extent.flush(); // Ensure the report is updated after each test
	}

	@AfterSuite
	public void tearDownExtentReports() {
		if (extent != null) {
			extent.flush(); // Write the report to file
		}
	}
}
