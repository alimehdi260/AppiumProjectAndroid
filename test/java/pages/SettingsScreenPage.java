package pages;

import static TestCases.SettingsScreenTest.test;

import org.openqa.selenium.By;
import org.testng.asserts.SoftAssert;

import base.BaseSetup;

public class SettingsScreenPage extends BaseSetup {
	public By SettingsButton = By.id("com.globalrescue.consumer:id/b_settings");
	public By title = By.id("com.globalrescue.consumer:id/title");
	public By UserName = By.id("com.globalrescue.consumer:id/tv_username");
	public By ConfigurationsLabel = By.id("com.globalrescue.consumer:id/cl_text_configuration");
	public By EmergencyContactLabel = By.id("com.globalrescue.consumer:id/tv_mute_travel_city");
	public By ChangePasswordLabel = By.id("com.globalrescue.consumer:id/tv_change_password");
	public By LocationSharingLabel = By.id("com.globalrescue.consumer:id/tv_gps_fetch_timeout");
	public By UnitPreferencesLabel = By.id("com.globalrescue.consumer:id/tv_unitpreferences");
	public By HelpLabelHeading = By.id("com.globalrescue.consumer:id/textView");
	public By PoliciesAgreementsLabel = By.id("com.globalrescue.consumer:id/tv_policy_agreement");
	public By WalkthroughLabel = By.id("com.globalrescue.consumer:id/tv_app_feature_walkthrough");
	public By HelpLabel = By.id("com.globalrescue.consumer:id/tv_help");
	public By VersionLabel = By.id("com.globalrescue.consumer:id/tv_version");
	public By LogoutLabel = By.id("com.globalrescue.consumer:id/tv_logout");


	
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
	
	private String GetText(By element) {
		return driver.findElement(element).getText();
	}

	public void ButtonClick(By Button){
		driver.findElement(Button).click();
	}

}
