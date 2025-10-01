package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import io.appium.java_client.android.AndroidDriver;

public class PermissionsPage {
    private AndroidDriver driver;
    private WebDriverWait wait;

    public PermissionsPage(AndroidDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    private By continueButton = By.id("com.globalrescue.consumer:id/continue_btn");
    private By NotificationPermissionButton = By.id("com.android.permissioncontroller:id/permission_allow_button");
    private By locationPermissionButton = By.id("com.android.permissioncontroller:id/permission_allow_foreground_only_button");
    private By cameraPermissionButton = By.id("com.android.permissioncontroller:id/permission_allow_foreground_only_button");
    private By notificationsPermissionButton = By.id("com.android.permissioncontroller:id/permission_allow_button");

    public void allowAllPermissions() throws InterruptedException {
    	
    	Thread.sleep(5000);
        wait.until(ExpectedConditions.elementToBeClickable(continueButton)).click();
        Thread.sleep(3000);
        wait.until(ExpectedConditions.elementToBeClickable(NotificationPermissionButton)).click();
        Thread.sleep(3000);
    }
}
