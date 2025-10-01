package pages;

import static TestCases.TCPRhomeScreenTest.test;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.asserts.SoftAssert;

import base.BaseSetup;

public class TCPRhomeScreenPage extends BaseSetup{
	public By SettingsButton = By.id("com.globalrescue.consumer:id/b_settings");
	public By SwitchMembership = By.id("com.globalrescue.consumer:id/tv_change_membership");
	public By SelectTCPR = By.xpath("//android.widget.TextView[@resource-id=\"com.globalrescue.consumer:id/tvMembershipType\" and @text=\"TotalCare PRiority Family 1 Year \"]");
	public By CountineButton = By.id("com.globalrescue.consumer:id/totalCareRequest");
	public By NextButton = By.id("com.globalrescue.consumer:id/btn_next");
	public By PasswordTextFeild = By.id("com.globalrescue.consumer:id/password_text");
	public By LogInButton = By.id("com.globalrescue.consumer:id/sign_in_button");
    public By SkipButton = By.id("com.globalrescue.consumer:id/toolbar_skip");

    public By EmergencyTitle = By.id("com.globalrescue.consumer:id/tvEmergencyTitle");
    public By EmergencyDescription = By.id("com.globalrescue.consumer:id/tvEmergencyDesc");
    public By TCpriorityTitle = By.id("com.globalrescue.consumer:id/totalCarePriorityTitle");
    public By TCpriorityDescription = By.id("com.globalrescue.consumer:id/totalCarePriorityDesc");
    public By FamilyManagementTitle = By.id("com.globalrescue.consumer:id/familyManagementTitle");
    public By FamilyManagementDescription = By.id("com.globalrescue.consumer:id/familyManagementDesc");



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
	
	
	
}
