package pages;

import static TestCases.TCPRiorityTest.test;

import java.time.Duration;
import java.util.Arrays;

import org.openqa.selenium.By;
import org.openqa.selenium.Point;
import org.openqa.selenium.interactions.Pause;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.asserts.SoftAssert;

import base.BaseSetup;

public class TCPRiorityPage extends BaseSetup {

	public By TCPRcell = By.id("com.globalrescue.consumer:id/totalCarePriorityTitle");
	public By TCPRscreenTitle = By.id("com.globalrescue.consumer:id/title");
	public By EmptyScreenLogo = By.id("com.globalrescue.consumer:id/iv_empty_requested");
	public By RequestConsultButton = By.id("com.globalrescue.consumer:id/btnRequestConsult");
	
	public By UserSelect = By.id("com.globalrescue.consumer:id/tvMemberName");
	public By EmergencyPopUpTitle = By.id("com.globalrescue.consumer:id/tvTitle");
	public By EmergencyPopUpDescription = By.id("com.globalrescue.consumer:id/tvDesc1");
	public By ContinueButton = By.id("com.globalrescue.consumer:id/totalCareRequest");
	public By OnlineConsultButton = By.xpath("(//android.widget.TextView[@text=\"\"])[1]");
	public By locationButton = By.xpath("(//android.widget.TextView[@text=\"\"])[2]");
	public By MedicalReason = By
			.xpath("//android.widget.ListView/android.view.View/android.view.View/android.widget.EditText");
	public By CloseButton = By.id("com.android.chrome:id/close_button");
	public By ConsultStatusLabel = By.id("com.globalrescue.consumer:id/tv_status_text");
	public By UserName = By.id("com.globalrescue.consumer:id/tv_user_name");
	public By ConsultType = By.id("com.globalrescue.consumer:id/tv_consult_type");
	public By TimeStatusLabel = By.id("com.globalrescue.consumer:id/tvDate");

	public By HospitalVisitConsultButton = By.xpath("(//android.widget.TextView[@text=\"\"])[2]");
	public By OkButton = By.xpath("//android.widget.Button[@text=\"OK\"]");
	public By ConfirmationTitle = By.xpath("//android.widget.TextView[@text=\"CONFIRMATION\"]");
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
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).click();
	}

	public void writeText(By locator, String text) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).sendKeys(text);

	}

	public void verifyCarousel(By locator, String expectedText, String elementName, SoftAssert softAssert) {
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

	public void SwipeUpPopUP() {

		final var finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
		var start = new Point(466, 1810);
		var end = new Point(475, 941);
		var swipe = new Sequence(finger, 1);
		swipe.addAction(finger.createPointerMove(Duration.ofMillis(0), PointerInput.Origin.viewport(), start.getX(),
				start.getY()));
		swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
		swipe.addAction(finger.createPointerMove(Duration.ofMillis(1000), PointerInput.Origin.viewport(), end.getX(),
				end.getY()));
		swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
		driver.perform(Arrays.asList(swipe));

	}
	public void ClickSubmitButton() {

		final var finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
		var tapPoint = new Point(869, 2184);
		var tap = new Sequence(finger, 1);
		tap.addAction(
				finger.createPointerMove(Duration.ofMillis(0), PointerInput.Origin.viewport(), tapPoint.x, tapPoint.y));
		tap.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
		tap.addAction(new Pause(finger, Duration.ofMillis(50)));
		tap.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
		driver.perform(Arrays.asList(tap));

	}

	public void ClickOnNoToAllAgain() {

		final var finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
		var tapPoint = new Point(302, 1330);
		var tap = new Sequence(finger, 1);
		tap.addAction(
				finger.createPointerMove(Duration.ofMillis(0), PointerInput.Origin.viewport(), tapPoint.x, tapPoint.y));
		tap.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
		tap.addAction(new Pause(finger, Duration.ofMillis(50)));
		tap.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
		driver.perform(Arrays.asList(tap));

		tapPoint = new Point(302, 1531);
		tap = new Sequence(finger, 1);
		tap.addAction(
				finger.createPointerMove(Duration.ofMillis(0), PointerInput.Origin.viewport(), tapPoint.x, tapPoint.y));
		tap.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
		tap.addAction(new Pause(finger, Duration.ofMillis(50)));
		tap.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
		driver.perform(Arrays.asList(tap));

		tapPoint = new Point(307, 1781);
		tap = new Sequence(finger, 1);
		tap.addAction(
				finger.createPointerMove(Duration.ofMillis(0), PointerInput.Origin.viewport(), tapPoint.x, tapPoint.y));
		tap.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
		tap.addAction(new Pause(finger, Duration.ofMillis(50)));
		tap.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
		driver.perform(Arrays.asList(tap));

	}

	public void SelectTime() {

		final var finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
		var tapPoint = new Point(398, 1622);
		var tap = new Sequence(finger, 1);
		tap.addAction(
				finger.createPointerMove(Duration.ofMillis(0), PointerInput.Origin.viewport(), tapPoint.x, tapPoint.y));
		tap.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
		tap.addAction(new Pause(finger, Duration.ofMillis(50)));
		tap.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
		driver.perform(Arrays.asList(tap));

	}

	public void SwipeDown() {

		final var finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
		var start = new Point(475, 821);
		var end = new Point(485, 1886);
		var swipe = new Sequence(finger, 1);
		swipe.addAction(finger.createPointerMove(Duration.ofMillis(0), PointerInput.Origin.viewport(), start.getX(),
				start.getY()));
		swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
		swipe.addAction(finger.createPointerMove(Duration.ofMillis(1000), PointerInput.Origin.viewport(), end.getX(),
				end.getY()));
		swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
		driver.perform(Arrays.asList(swipe));

	}

	public void SwipeUp() {

		final var finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
		var start = new Point(494, 1958);
		var end = new Point(494, 634);
		var swipe = new Sequence(finger, 1);
		swipe.addAction(finger.createPointerMove(Duration.ofMillis(0), PointerInput.Origin.viewport(), start.getX(),
				start.getY()));
		swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
		swipe.addAction(finger.createPointerMove(Duration.ofMillis(1000), PointerInput.Origin.viewport(), end.getX(),
				end.getY()));
		swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
		driver.perform(Arrays.asList(swipe));

	}

	public void clickOnMedicalReason() {

		final var finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
		var tapPoint = new Point(430, 2031);
		var tap = new Sequence(finger, 1);
		tap.addAction(
				finger.createPointerMove(Duration.ofMillis(0), PointerInput.Origin.viewport(), tapPoint.x, tapPoint.y));
		tap.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
		tap.addAction(new Pause(finger, Duration.ofMillis(50)));
		tap.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
		driver.perform(Arrays.asList(tap));

	}

	public void selectOnMedicalReason() {

		final var finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
		var tapPoint = new Point(144, 701);
		var tap = new Sequence(finger, 1);
		tap.addAction(
				finger.createPointerMove(Duration.ofMillis(0), PointerInput.Origin.viewport(), tapPoint.x, tapPoint.y));
		tap.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
		tap.addAction(new Pause(finger, Duration.ofMillis(50)));
		tap.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
		driver.perform(Arrays.asList(tap));

	}

	public void clickBackButton() {

		final var finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
		var tapPoint = new Point(254, 2333);
		var tap = new Sequence(finger, 1);
		tap.addAction(
				finger.createPointerMove(Duration.ofMillis(0), PointerInput.Origin.viewport(), tapPoint.x, tapPoint.y));
		tap.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
		tap.addAction(new Pause(finger, Duration.ofMillis(50)));
		tap.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
		driver.perform(Arrays.asList(tap));

	}

	public void clickeMedicalConcern() {

		final var finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
		var start = new Point(480, 1104);
		var end = new Point(485, 1104);
		var swipe = new Sequence(finger, 1);
		swipe.addAction(finger.createPointerMove(Duration.ofMillis(0), PointerInput.Origin.viewport(), start.getX(),
				start.getY()));
		swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
		swipe.addAction(finger.createPointerMove(Duration.ofMillis(1000), PointerInput.Origin.viewport(), end.getX(),
				end.getY()));
		swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
		driver.perform(Arrays.asList(swipe));

	}

	public void writeMedicalConcern() {

		final var finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
		var tapPoint = new Point(542, 1834);
		var tap = new Sequence(finger, 1);
		tap.addAction(
				finger.createPointerMove(Duration.ofMillis(0), PointerInput.Origin.viewport(), tapPoint.x, tapPoint.y));
		tap.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
		tap.addAction(new Pause(finger, Duration.ofMillis(50)));
		tap.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
		driver.perform(Arrays.asList(tap));

	}

	public void ClickOnNoAll() throws InterruptedException {
		Thread.sleep(2000);

		final var finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
		var tapPoint = new Point(389, 1128);
		var tap = new Sequence(finger, 1);
		tap.addAction(
				finger.createPointerMove(Duration.ofMillis(0), PointerInput.Origin.viewport(), tapPoint.x, tapPoint.y));
		tap.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
		tap.addAction(new Pause(finger, Duration.ofMillis(50)));
		tap.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
		driver.perform(Arrays.asList(tap));
		Thread.sleep(2000);

		tapPoint = new Point(379, 1320);
		tap = new Sequence(finger, 1);
		tap.addAction(
				finger.createPointerMove(Duration.ofMillis(0), PointerInput.Origin.viewport(), tapPoint.x, tapPoint.y));
		tap.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
		tap.addAction(new Pause(finger, Duration.ofMillis(50)));
		tap.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
		driver.perform(Arrays.asList(tap));

		Thread.sleep(2000);

		tapPoint = new Point(389, 1526);
		tap = new Sequence(finger, 1);
		tap.addAction(
				finger.createPointerMove(Duration.ofMillis(0), PointerInput.Origin.viewport(), tapPoint.x, tapPoint.y));
		tap.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
		tap.addAction(new Pause(finger, Duration.ofMillis(50)));
		tap.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
		driver.perform(Arrays.asList(tap));

		Thread.sleep(2000);

		tapPoint = new Point(355, 1786);
		tap = new Sequence(finger, 1);
		tap.addAction(
				finger.createPointerMove(Duration.ofMillis(0), PointerInput.Origin.viewport(), tapPoint.x, tapPoint.y));
		tap.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
		tap.addAction(new Pause(finger, Duration.ofMillis(50)));
		tap.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
		driver.perform(Arrays.asList(tap));

		Thread.sleep(2000);

	}

	public void ClickOnSubmitButton() {

		final var finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
		var tapPoint = new Point(893, 2184);
		var tap = new Sequence(finger, 1);
		tap.addAction(
				finger.createPointerMove(Duration.ofMillis(0), PointerInput.Origin.viewport(), tapPoint.x, tapPoint.y));
		tap.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
		tap.addAction(new Pause(finger, Duration.ofMillis(50)));
		tap.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
		driver.perform(Arrays.asList(tap));

	}

	public void AgreeANDContinue() {

		final var finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
		var tapPoint = new Point(797, 1949);
		var tap = new Sequence(finger, 1);
		tap.addAction(
				finger.createPointerMove(Duration.ofMillis(0), PointerInput.Origin.viewport(), tapPoint.x, tapPoint.y));
		tap.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
		tap.addAction(new Pause(finger, Duration.ofMillis(50)));
		tap.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
		driver.perform(Arrays.asList(tap));

	}
	public void SwipeUpPopUP2() {

		final var finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
		var start = new Point(542, 1646);
		var end = new Point(523, 802);
		var swipe = new Sequence(finger, 1);
		swipe.addAction(finger.createPointerMove(Duration.ofMillis(0), PointerInput.Origin.viewport(), start.getX(),
				start.getY()));
		swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
		swipe.addAction(finger.createPointerMove(Duration.ofMillis(1000), PointerInput.Origin.viewport(), end.getX(),
				end.getY()));
		swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
		driver.perform(Arrays.asList(swipe));

	}
}
