package pages;

import static TestCases.ChangePasswordANDUnitPreferencesTest.test;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.asserts.SoftAssert;

import base.BaseSetup;

public class ChangePasswordANDUnitPreferencesPage extends BaseSetup{
	
	public By ChangePasswordButton = By.id("com.globalrescue.consumer:id/cl_change_password");
	
	public By ChangePasswordTitle = By.id("com.globalrescue.consumer:id/textView15");
	public By CurrentPasswordLabel = By.id("com.globalrescue.consumer:id/te");
	public By CurrentPasswordTextFeild = By.id("com.globalrescue.consumer:id/et_old_password");
	
	public By NewPasswordLabel = By.id("com.globalrescue.consumer:id/textView16");
	public By NewPasswordTextFeild = By.id("com.globalrescue.consumer:id/et_new_password");
	
	public By ConfirmPasswordLabel = By.xpath("//android.widget.TextView[@text=\"Confirm Password\"]");
	public By ConfirmPasswordTextFeild = By.id("com.globalrescue.consumer:id/et_confirm_password");
	
	public By CancelButton = By.xpath("//android.widget.TextView[@text=\"Cancel\"]");
	public By UpdateButton = By.xpath("//android.widget.TextView[@text=\"Update\"]");

	public By SuccessMessage = By.id("com.globalrescue.consumer:id/notificationText");
	
	public By UnitPreferenceButton = By.id("com.globalrescue.consumer:id/tv_unitpreferences");

	public By UnitPreferenceTitle = By.xpath("//android.widget.TextView[@text=\"Unit Preferences\"]");
	public By DistanceScaleLabel = By.xpath("//android.widget.TextView[@text=\"Distance Scale\"]");
	
	public By MilesLabel = By.xpath("//android.widget.TextView[@text=\"Miles\"]");
	public By KilometersLabel = By.xpath("//android.widget.TextView[@text=\"Kilometers\"]");

	public By BackButton = By.xpath("//android.widget.Button");
	public By BackButton2 = By.id("com.globalrescue.consumer:id/toolbar_back");

	public By switchMembershipButton = By.id("com.globalrescue.consumer:id/tv_change_membership");
	public By selectFamilyMembership = By.xpath("//android.widget.TextView[@resource-id=\"com.globalrescue.consumer:id/tvMembershipType\" and @text=\"Family 2 Years 365 days abroad per trip Medical and High Altitude\"]");
	public By ContinueButton = By.id("com.globalrescue.consumer:id/totalCareRequest");
	
	public By SettingsButton = By.id("com.globalrescue.consumer:id/b_settings");
	public By LocationSharingButton = By.id("com.globalrescue.consumer:id/cl_location_sharing");
	
	public By LocationSharingTitle = By.xpath("(//android.widget.TextView[@text=\"Location Sharing\"])[2]");
	public By LocationSharingLabel = By.xpath("(//android.widget.TextView[@text=\"Location Sharing\"])[1]");
	public By LocationSharingDescription = By.xpath("//android.widget.TextView[@text=\"This setting applies to all app features except automatic location sharing during an active emergency.\"]");
	public By ErrorMessageText = By.xpath("//android.widget.TextView[@text=\"Global Rescue needs location permission to be set to 'Always' to keep your shared location up to date.\"]");
	public By TrackingModeLabel = By.xpath("//android.widget.TextView[@text=\"Tracking Mode\"]");
	public By UltraLightLabel = By.xpath("//android.widget.TextView[@text=\"Ultra Light\"]");
	
	public By BalancedLabel = By.xpath("//android.widget.TextView[@text=\"Balanced\"]");
	public By HighAccuracyLabel = By.xpath("//android.widget.TextView[@text=\"High Accuracy\"]");
	public By BatteryUsageLabel = By.xpath("//android.widget.TextView[@text=\"Battery Usage\"]");
	public By AccuracyLabel = By.xpath("//android.widget.TextView[@text=\"Accuracy\"]");
	public By ModerateBatteryUsageLabel = By.xpath("//android.widget.TextView[@text=\"Medium (Moderate battery usage)\"]");
	public By FrequentLocationUpdatesLabel = By.xpath("//android.widget.TextView[@text=\"Medium (Frequent location updates)\"]");
	public By RadioButton1 = By.xpath("//androidx.compose.ui.platform.ComposeView/android.view.View/android.view.View/android.widget.RadioButton[1]");
	public By RadioButton2 = By.xpath("//androidx.compose.ui.platform.ComposeView/android.view.View/android.view.View/android.widget.RadioButton[2]");
	public By RadioButton3 = By.xpath("//androidx.compose.ui.platform.ComposeView/android.view.View/android.view.View/android.widget.RadioButton[3]");
	
	public By ModerateBatteryUsageLabel2 = By.xpath("//android.widget.TextView[@text=\"Low (Conserves battery)\"]");
	public By FrequentLocationUpdatesLabel2 = By.xpath("//android.widget.TextView[@text=\"Low (Infrequent location updates)\"]");
	
	public By ModerateBatteryUsageLabel3 = By.xpath("//android.widget.TextView[@text=\"High (May drain battery faster)\"]");
	public By FrequentLocationUpdatesLabel3 = By.xpath("//android.widget.TextView[@text=\"High (Very frequent location updates)\"]");
	
	public By BackButton3 = By.xpath("//androidx.compose.ui.platform.ComposeView/android.view.View/android.view.View/android.view.View[3]/android.view.View/android.widget.Button");


	
	SoftAssert softAssert = new SoftAssert();

	public void verifyElementText(By locator, String expectedText, String elementName, SoftAssert softAssert) {
		try {
			String actualText = driver.findElement(locator).getText().trim();
			softAssert.assertEquals(actualText, expectedText, elementName + " text mismatch");
			test.pass("✅ " + elementName + " text matched: " + actualText);
			System.out.println("✅ " + elementName + " text matched: " + actualText);
		} catch (Exception e) {
			test.fail("❌ Failed to verify text of " + elementName + ": " + e.getMessage());
			softAssert.fail("❌ Could not verify text of " + elementName);
			System.out.println("❌ Failed to verify text of " + elementName + ": " + e.getMessage());
		}
	}

	public void ButtonClick(By locator) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).click();
	}

	public void writeText(By locator, String text) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).sendKeys(text);

	}
}
