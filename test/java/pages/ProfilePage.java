package pages;

import static TestCases.ProfileTests.test;

import java.time.Duration;
import java.util.Arrays;

import org.openqa.selenium.By;
import org.openqa.selenium.Point;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.asserts.SoftAssert;

import base.BaseSetup;

public class ProfilePage extends BaseSetup{
	
    public By SettingsButton = By.id("com.globalrescue.consumer:id/b_settings");
    public By ProfileButton = By.id("com.globalrescue.consumer:id/ll_intro");
    public By EditButton = By.id("com.globalrescue.consumer:id/editProfile");
    public By UpdateProfileTitle = By.id("com.globalrescue.consumer:id/title");
    public By ChangeImageButton = By.id("com.globalrescue.consumer:id/changeImage");
    public By RemoveImageButton = By.id("com.globalrescue.consumer:id/removeImage");
    public By PersonalInformationLabel = By.xpath("//android.widget.TextView[@text=\"Personal Information\"]");
    public By FirstNameLabel = By.id("com.globalrescue.consumer:id/tvFirstName");
    public By FirstNameTextFeild = By.id("com.globalrescue.consumer:id/et_firstName");
    
    public By LastNameLabel = By.id("com.globalrescue.consumer:id/tvLastName");
    public By LastNameTextFeild = By.id("com.globalrescue.consumer:id/et_lastName");
    
    public By DOBLabel = By.id("com.globalrescue.consumer:id/tvDob");
    public By DOBTextFeild = By.id("com.globalrescue.consumer:id/et_dateOfBirth");
    
    public By GenderLabel = By.id("com.globalrescue.consumer:id/tvGender");
    public By MaleGenderLabel = By.id("com.globalrescue.consumer:id/rbMale");
    public By FemaleGenderLabel = By.id("com.globalrescue.consumer:id/rbFemale");
    
    
    public By EmailLabel = By.id("com.globalrescue.consumer:id/tvEmail");
    public By EmailTextFeild = By.id("com.globalrescue.consumer:id/et_Email");
    
    public By PhoneLabel = By.id("com.globalrescue.consumer:id/tvPhone");
    public By PhoneTextFeild = By.id("com.globalrescue.consumer:id/phone_number");
    public By PhoneCountryFlag = By.id("com.globalrescue.consumer:id/countryFlag");
    public By PhoneCountryCode = By.id("com.globalrescue.consumer:id/countryCode");
    
    public By SatellitPhoneLabel = By.id("com.globalrescue.consumer:id/tvSatellietePhone");
    public By SatellitPhoneCountryCode = By.id("com.globalrescue.consumer:id/SatellieteCountryCode");
    public By SatellitPhoneLabelText = By.id("com.globalrescue.consumer:id/Satelliete_phone_number");
    
    public By MailingAddressLabel = By.xpath("//android.widget.TextView[@text=\"Mailing Address\"]");
    public By AddressLine1Label = By.id("com.globalrescue.consumer:id/tvAddressLine1");
    public By AddressLine1TextFeild = By.id("com.globalrescue.consumer:id/et_addressLine1");
    
    public By AddressLine2Label = By.id("com.globalrescue.consumer:id/tvAddressLine2");
    public By AddressLine2TextFeild = By.id("com.globalrescue.consumer:id/et_addressLine2");
    public By CityStateCountry = By.id("com.globalrescue.consumer:id/tvCityStateCountry");
    public By CityStateCountryTextFiled1 = By.id("com.globalrescue.consumer:id/cityStateCountryValue");
    public By ZipCodeLabel = By.id("com.globalrescue.consumer:id/tvZipCode");
    public By ZipCodeTextFeild = By.id("com.globalrescue.consumer:id/et_zipcode");
    public By UpdateButton = By.id("com.globalrescue.consumer:id/saveFamilyMember");
    
    public By CameraButton = By.id("com.globalrescue.consumer:id/ivIcon");
    public By CameraPermissionButton = By.id("com.android.permissioncontroller:id/permission_allow_foreground_only_button");
    public By ShutterButton = By.id("com.android.camera2:id/shutter_button");
    public By DoneButton = By.id("com.android.camera2:id/done_button");
    public By CropButton = By.id("com.globalrescue.consumer:id/btnCrop");
    
    public By SuccessMessage = By.id("com.globalrescue.consumer:id/notificationText");
    public By UserName = By.id("com.globalrescue.consumer:id/tvFamilyMemberName");
    public By UserEmail = By.id("com.globalrescue.consumer:id/tvFamilyMemberEmail");
    public By PersonalDetailsLabel = By.xpath("//android.widget.TextView[@text=\"Personal Details\"]");
   
    public By PhoneUpdatedLabel = By.xpath("//android.widget.TextView[@text=\"Phone\"]");
    public By SatellitePhoneLabel = By.xpath("//android.widget.TextView[@text=\"Satellite Phone\"]");
    public By DOBupdatedLabel = By.xpath("//android.widget.TextView[@text=\"Date of Birth\"]");
    public By RelationShipLabel = By.xpath("//android.widget.TextView[@text=\"Relationship\"]");
    public By GenderUpdateLabel = By.xpath("//android.widget.TextView[@text=\"Gender\"]");
    public By MailingAddress = By.id("com.globalrescue.consumer:id/tvAddress");

    public By PhoneNumberValue = By.id("com.globalrescue.consumer:id/tvPhoneValue");
    public By SatellitePhoneNumberValue = By.id("com.globalrescue.consumer:id/tvSettelitePhoneValue");
    public By DobValue = By.id("com.globalrescue.consumer:id/tvdobValue");
    public By RelationShipValue = By.id("com.globalrescue.consumer:id/tvRelationValue");
    public By GenderValue = By.id("com.globalrescue.consumer:id/tvGenderValue");
    public By AddressValue = By.id("com.globalrescue.consumer:id/tvAddressValue");
    public By BackButton = By.id("com.globalrescue.consumer:id/toolbar_back");
    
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
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).click();
    }
	
	public void writeText(By locator, String text) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).sendKeys(text);
			
	}
	
	public void swipeDown() {

		final var finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
		var start = new Point(557, 2412);
		var end = new Point (646, 1227);
		var swipe = new Sequence(finger, 1);
		swipe.addAction(finger.createPointerMove(Duration.ofMillis(0),
				PointerInput.Origin.viewport(), start.getX(), start.getY()));
		swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
		swipe.addAction(finger.createPointerMove(Duration.ofMillis(1000),
				PointerInput.Origin.viewport(), end.getX(), end.getY()));
		swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
		driver.perform(Arrays.asList(swipe));
  
	}
	
	public void swipeUp() {

		final var finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
		var start = new Point(640, 688);
		var end = new Point (658, 2005);
		var swipe = new Sequence(finger, 1);
		swipe.addAction(finger.createPointerMove(Duration.ofMillis(0),
				PointerInput.Origin.viewport(), start.getX(), start.getY()));
		swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
		swipe.addAction(finger.createPointerMove(Duration.ofMillis(1000),
				PointerInput.Origin.viewport(), end.getX(), end.getY()));
		swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
		driver.perform(Arrays.asList(swipe));
  
	}
}
