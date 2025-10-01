package pages;

import static TestCases.EmergencyContactTest.test;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.asserts.SoftAssert;

import base.BaseSetup;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;

public class EmergencyContact extends BaseSetup{
	
    SoftAssert softAssert = new SoftAssert();


	private By Settings = By.id("com.globalrescue.consumer:id/b_settings");
	public By FirstName = By.id("com.globalrescue.consumer:id/tvFirstName");
	public By FirstNameTextFeild = By.id("com.globalrescue.consumer:id/et_firstName");
	public By LastName = By.id("com.globalrescue.consumer:id/tvLastName");
	public By RelationShip = By.id("com.globalrescue.consumer:id/tvRelationShip");
	public By title = By.id("com.globalrescue.consumer:id/title");
	public By Email = By.id("com.globalrescue.consumer:id/tvEmail");
	public By Phone = By.id("com.globalrescue.consumer:id/tvPhone");
	public By MobilePhone = By.id("com.globalrescue.consumer:id/tvSatellietePhone");
	public By CountryFlag = By.id("com.globalrescue.consumer:id/countryFlag");

	 public By FirstNameTextField = By.id("com.globalrescue.consumer:id/et_firstName");
	 public By LastNameTextField = By.id("com.globalrescue.consumer:id/et_lastName");
	 public By EmailTextField = By.id("com.globalrescue.consumer:id/et_Email");
	 public By PrimaryPhoneTextField = By.id("com.globalrescue.consumer:id/phone_number");
     public By MobilePhoneTextField = By.id("com.globalrescue.consumer:id/et_mobilephonenumber");
     
     public By UpdateButton = By.id("com.globalrescue.consumer:id/saveFamilyMember");
     
     public By  SuccessMessage = By.id("com.globalrescue.consumer:id/notificationText");
     public By  EmergencyContactUpdatedName = By.id("com.globalrescue.consumer:id/tvFamilyMemberName");
     public By  UpdatedEmail = By.id("com.globalrescue.consumer:id/tvEmailValue");
     public By  EmailValue = By.id("com.globalrescue.consumer:id/tvEmailValue");
     public By  RelationshipValue = By.id("com.globalrescue.consumer:id/tvRelationshipValue");
     public By  PhoneValue = By.id("com.globalrescue.consumer:id/tvPrimaryPhoneValue");
     public By  MobilePhoneValue = By.id("com.globalrescue.consumer:id/tvMobilePhoneValue");
  
     public By RelationshipLabel = By.id("com.globalrescue.consumer:id/tvRelationship");    
     public By PrimaryPhoneLabel = By.id("com.globalrescue.consumer:id/tvPrimaryPhone");
     public By MobilePhoneLabel = By.id("com.globalrescue.consumer:id/tvMobilePhone");
     
	public void SettingsButtonClick() {
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(Settings)).click();

	}
	public void EContactButtonClick() {
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("com.globalrescue.consumer:id/cl_emergency_contact"))).click();

	}
	public String EmergencyContactTtitle() {
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("com.globalrescue.consumer:id/title"))).getText();

	}
	
	public void BackButtonClick() {
		driver.findElement(By.id("com.globalrescue.consumer:id/toolbar_back")).click();

	}
	
	public void EditButtonClick() {
        driver.findElement(By.id("com.globalrescue.consumer:id/editProfile")).click();

	}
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
	
	
}
