package pages;

import static TestCases.ReleaseFormsTests.test;

import base.BaseSetup;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

import java.time.Duration;

import base.BaseSetup;

public class ReleaseFormsPage extends BaseSetup{
	
		
    SoftAssert softAssert = new SoftAssert();
    public By ReleaseFormstitle = By.xpath("//android.widget.TextView[@text=\"Release Forms\"]");
    public By ReleaseFormsDescription = By.xpath("//android.widget.TextView[@text=\"E-sign your medical records and release forms\"]");
    public By UseAnotherAccount = By.xpath("//android.widget.Button[@resource-id=\"com.android.chrome:id/signin_fre_dismiss_button\"]");
    public By GotIt = By.xpath("//android.widget.Button[@resource-id=\"com.android.chrome:id/ack_button\"]");
    public By Urltitle = By.xpath("//android.widget.TextView[@resource-id=\"com.android.chrome:id/title_bar\"]");
    public By CloseIcon = By.xpath("//android.widget.ImageButton[@content-desc=\"Close tab\"]");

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

}
