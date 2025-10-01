package pages;

import base.BaseSetup;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

import java.time.Duration;

import static TestCases.TCPRmemberShipDetailsTest.test;

public class TCPRmemberShipDetailsPage extends BaseSetup {
    SoftAssert softAssert = new SoftAssert();

    private final By membershipDetailsCellTitle = By.id("com.globalrescue.consumer:id/tvMemberShipCardTitle");
    private final By membershipDetailsCellDescription = By.id("com.globalrescue.consumer:id/tvMembershipCardDesc");
    private final By membershipDetailsCellLogo = By.xpath("//android.widget.LinearLayout[@resource-id=\"com.globalrescue.consumer:id/iv_membership\"]/android.widget.ImageView");

    //Details page
    public By title = By.id("com.globalrescue.consumer:id/title");
    public By membershipName = By.id("com.globalrescue.consumer:id/tvMembershipName");
    public By membershipDetails = By.id("com.globalrescue.consumer:id/tvMembershipDetails");
    public By membershipCard = By.id("com.globalrescue.consumer:id/tvMembershipCard");
    public By ivHeader = By.id("com.globalrescue.consumer:id/ivHeader");
    public By memberName = By.id("com.globalrescue.consumer:id/tvMemberName");
    public By membershipId = By.id("com.globalrescue.consumer:id/tvMemberShipId");
    public By membershipType = By.id("com.globalrescue.consumer:id/tvMemberShipType");
    public By startDateTitle = By.id("com.globalrescue.consumer:id/tvMemberShipStartDate");
    public By startDateValue = By.id("com.globalrescue.consumer:id/memberShipStartDateValue");
    public By endDateTitle = By.id("com.globalrescue.consumer:id/tvMemberShipEndDate");
    public By endDateValue = By.id("com.globalrescue.consumer:id/memberShipEndDateValue");

    public By hotlineText = AppiumBy.androidUIAutomator("new UiSelector().text(\"Medical and Security Operations Hotline:\")");
    public By emergencyNumber = By.id("com.globalrescue.consumer:id/tvEmergencyNumber");
    public By emergencyLabel = By.xpath("//android.widget.TextView[@text='For Emergency: ']");

    public By emergencyEmail = By.id("com.globalrescue.consumer:id/tvEmergencyEmail");
    public By nonEmergencyLabel = By.xpath("//android.widget.TextView[@text=\"For Non-Emergency: \"]");
    public By nonEmergencyEmail = By.id("com.globalrescue.consumer:id/tvNonEmergencyEmail");
    public By usTollFreeLabel = By.xpath("//android.widget.TextView[@text=\"US Toll Free: \"]");
    public By usTollFreeNumber = By.id("com.globalrescue.consumer:id/tvustollfreeNumber");
    private By DetailsExpand = By.id("com.globalrescue.consumer:id/accordianLayout");
    
   

    public void verifyElementDisplayed(By locator, String elementName) {
        try {
            boolean isDisplayed = driver.findElement(locator).isDisplayed();
            softAssert.assertTrue(isDisplayed, elementName + " should be displayed");
            test.pass("✅ " + elementName + " is displayed");
            System.out.println("✅ " + elementName + " is displayed");
        } catch (Exception e) {
            test.fail("❌ " + elementName + " is not displayed: " + e.getMessage());
            softAssert.fail("❌ " + elementName + " is not displayed");
            System.out.println("❌ " + elementName + " is not displayed: " + e.getMessage());
        }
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

    public WebElement getMembershipDetailsLabel() {
        return driver.findElement(By.id("com.globalrescue.consumer:id/tvMembershipDetails"));
    }

    public WebElement getCoverageLabel() {
        return driver.findElement(By.id("com.globalrescue.consumer:id/tvCoverage"));
    }

    public WebElement getCoverageValue() {
        return driver.findElement(By.id("com.globalrescue.consumer:id/tvCoverageValue"));
    }

    public WebElement getStatusLabel() {
        return driver.findElement(By.id("com.globalrescue.consumer:id/tvStatus"));
    }

    public WebElement getStatusValue() {
        return driver.findElement(By.id("com.globalrescue.consumer:id/tvStatusValue"));
    }

    public WebElement getPlanTypeLabel() {
        return driver.findElement(By.id("com.globalrescue.consumer:id/tvPlanType"));
    }

    public WebElement getPlanTypeValue() {
        return driver.findElement(By.id("com.globalrescue.consumer:id/tvPlanTypeValue"));
    }

    public WebElement getTermLabel() {
        return driver.findElement(By.id("com.globalrescue.consumer:id/tvTerm"));
    }

    public WebElement getTermValue() {
        return driver.findElement(By.id("com.globalrescue.consumer:id/tvTermValue"));
    }

    public WebElement getConsultsLabel() {
        return driver.findElement(By.id("com.globalrescue.consumer:id/tvConsult"));
    }

    public WebElement getConsultsValue() {
        return driver.findElement(By.id("com.globalrescue.consumer:id/tvConsultValue"));
    }

    public WebElement getStartDateLabel() {
        return driver.findElement(By.id("com.globalrescue.consumer:id/tvStartDate"));
    }

    public WebElement getStartDateValue() {
        return driver.findElement(By.id("com.globalrescue.consumer:id/tvStartDateValue"));
    }

    public WebElement getEndDateLabel() {
        return driver.findElement(By.id("com.globalrescue.consumer:id/tvEndDate"));
    }

    public WebElement getEndDateValue() {
        return driver.findElement(By.id("com.globalrescue.consumer:id/tvEndDateValue"));
    }

    public WebElement getAddressLabel() {
        return driver.findElement(By.id("com.globalrescue.consumer:id/tvAddress"));
    }

    public WebElement getAddressValue() {
        return driver.findElement(By.id("com.globalrescue.consumer:id/tvAddressValue"));
    }

    public WebElement getShareCardButton() {
        return driver.findElement(By.id("com.globalrescue.consumer:id/btnShareCard"));
    }

    public boolean isMembershipCellLogoDsiplayed() {
            wait = new WebDriverWait(driver, Duration.ofSeconds(30));
            WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(membershipDetailsCellLogo));
            return element.isDisplayed();
    }
    public String membershipDetailsCellTitleText() {
        WebElement element = driver.findElement(membershipDetailsCellTitle);
        return element.getText();
    }
    public String membershipDetailsCellDescriptionText() {
        WebElement element = driver.findElement(membershipDetailsCellDescription);
        return element.getText();
    }
    public void clickMembershipDetailsCell() {
        driver.findElement(membershipDetailsCellTitle).click();
    }
    
    public void clickMembershipDetailsExpandCell() {
        driver.findElement(DetailsExpand).click();
    }
    public void clickBackButton() {
        driver.findElement(By.id("com.globalrescue.consumer:id/toolbar_back")).click();
    }
}
