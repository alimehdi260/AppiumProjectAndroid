package TestCases;
//import commonPages.CommonFunctions; 

// For TestNG assertions
import io.github.cdimascio.dotenv.Dotenv;
import org.testng.annotations.Test;
import base.BaseSetup;
import pages.LoginPage;
import pages.PermissionsPage;
import utilities.AppiumUtils;
import utilities.ExtentReportsManager;
import org.testng.Assert;

import java.time.Duration;
import java.util.concurrent.TimeoutException;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.AfterClass;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

public class PreReq extends BaseSetup {
	public LoginPage loginPage;
	private WebDriverWait wait;
	private ExtentReports extent;
	private ExtentTest test;
	private PermissionsPage permissionsPage;
	private String randomEamil;
	Dotenv dotenv = Dotenv.load();

	@BeforeSuite
	public void setupExtentReports() {
		extent = ExtentReportsManager.getExtentReports();
	}

	@BeforeClass
	public void setup() {

		
		loginPage = new LoginPage(null, wait);
		wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		loginPage = new LoginPage(driver, wait);
		
		permissionsPage = new PermissionsPage(driver, wait); // Initialize permissionsPage
	}

	@Test(priority = 1)
	public void installAndLaunchApp() {
	    test = extent.createTest("Install and Launch App");
	    try {


	        if (driver.isAppInstalled("com.globalrescue.consumer")) {
	            System.out.println("App is already installed!");

	            driver.removeApp("com.globalrescue.consumer");
	            System.out.println("App Removed!");
	        }



        AppiumUtils.installAndLaunchApp(driver, dotenv.get("BuildPath"), "com.globalrescue.consumer");


			driver.activateApp("com.globalrescue.consumer"); // In case of CI/CD pipeline, remove this line and uncomment above code

			Thread.sleep(5000);
	        test.pass("✅ App installed and launched successfully.");
	        System.out.println("[INFO] App installed and launched successfully.");
	    } catch (Exception e) {
	        test.fail("❌ Failed to install and launch app. Error: " + e.getMessage());
	        System.err.println("[ERROR] Failed to install and launch app: " + e.getMessage());
	        e.printStackTrace();
	        Assert.fail("App installation and launch failed.", e);
	    }
	}
	
	@Test(priority = 2)
	public void AcceptPermissions() {
	    test = extent.createTest("Accept Permissions in App");
	    try {
	        permissionsPage.allowAllPermissions();
	        test.pass("✅ Permissions granted successfully.");
	        System.out.println("[INFO] Permissions granted successfully.");
	    } catch (Exception e) {
	        test.fail("❌ Failed to grant permissions. Error: " + e.getMessage());
	        System.err.println("[ERROR] Failed to grant permissions: " + e.getMessage());
	        e.printStackTrace();
	        Assert.fail("Permission handling failed.", e);
	    }
	}

	@Test(priority = 3)
	public void SignIn() {
	    test = extent.createTest("Sign in to the App");
	    try {
            loginPage.enterEmail(dotenv.get("EMAIL"));
            loginPage.clickNext();
            boolean isPasswordFieldVisible = loginPage.isPasswordFieldVisible();
            Assert.assertTrue(isPasswordFieldVisible, "Password field is not visible for valid email!");
            test.pass("Password field is displayed correctly for valid email.");
        } catch (AssertionError e) {
            test.fail("Password field is not displayed for valid email. Error: " + e.getMessage());
            throw e;
        }
	    password();

	}

	public void password() {
		 try {
	            loginPage.enterPassword(dotenv.get("PASSWORD"));
	            loginPage.clickLogin();
	            boolean isLoginSuccessful = loginPage.isLoginSuccessful();
	            Assert.assertTrue(isLoginSuccessful, "Login failed with valid credentials!");
	            test.pass("Login is successful with valid credentials.");
	        } catch (AssertionError e) {
	            test.fail("Login failed  with valid credentials. Error: " + e.getMessage());
	            throw e;
	        }
	}


	@AfterClass
	public void tearDown() {
		test = extent.createTest("TearDown", "Tearing down after the tests.");
		try {
			if (driver != null) {
				driver.quit();
				test.info("Driver session ended successfully.");
			}
		} catch (Exception e) {
			test.fail("Failed to quit the driver: " + e.getMessage());
		}
		extent.flush(); // Write the results to the report
	}
}
