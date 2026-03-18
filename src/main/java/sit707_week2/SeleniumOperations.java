package sit707_week2;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import com.google.common.io.Files;

/**
 * This class demonstrates Selenium locator APIs to identify HTML elements.
 * 
 * Details in Selenium documentation https://www.selenium.dev/documentation/webdriver/elements/locators/
 * 
 * @author Ahsan Habib
 */
public class SeleniumOperations {

	public static void sleep(int sec) {
		try {
			Thread.sleep(sec*1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	
	public static void officeworks_registration_page(String url) {
		// Step 1: Locate chrome driver folder in the local drive.
		System.setProperty("webdriver.chrome.driver", "C:/chromium/chromedriver-win64/chromedriver.exe");
		
		// Step 2: Use above chrome driver to open up a chromium browser.
		System.out.println("Fire up chrome browser.");
		WebDriver driver = new ChromeDriver();
		
		System.out.println("Driver info: " + driver);
		
		sleep(2);
	
		// Load a webpage in chromium browser.
		driver.get(url);
		driver.manage().window().maximize();

		// Wait for page to load properly
		sleep(4);
		
		/*
		 * How to identify a HTML input field -
		 * Step 1: Inspect the webpage, 
		 * Step 2: locate the input field, 
		 * Step 3: Find out how to identify it, by id/name/...
		 */
		
		// Find first input field which is firstname
		WebElement element = driver.findElement(By.id("firstname"));
		System.out.println("Found element: " + element);
		// Send first name
		element.sendKeys("Bharathkumar");
		
		//Last name
		WebElement lastName = driver.findElement(By.id("lastname"));
		lastName.sendKeys("CP");

		// Phone number
		WebElement phoneNumber = driver.findElement(By.id("phoneNumber"));
		phoneNumber.sendKeys("0412345678");

		// Email
		WebElement email = driver.findElement(By.id("email"));
		email.sendKeys("bharathkumar707test@gmail.com");

		// Password - intentionally weak so registration fails
		WebElement password = driver.findElement(By.id("password"));
		password.sendKeys("12345");

		// Confirm password - same weak password
		WebElement confirmPassword = driver.findElement(By.id("confirmPassword"));
		confirmPassword.sendKeys("12345");

		/*
		 * Identify button 'Create account' and click to submit using Selenium API.
		 */
		WebElement createAccountButton = driver.findElement(By.cssSelector("button[data-testid='account-action-btn']"));
		createAccountButton.click();

		// Wait for validation messages to appear
		sleep(3);

		/*
		 * Take screenshot using selenium API.
		 */
		File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		File destinationFile = new File("officeworks_registration_page.png");

		try {
			Files.copy(screenshot, destinationFile);
			System.out.println("Screenshot saved at: " + destinationFile.getAbsolutePath());
		} catch (IOException e) {
			e.printStackTrace();
		}

		
		
		// Sleep a while
		sleep(2);
		
		// close chrome driver
		driver.close();	
	}
	
	public static void kmart_registration_page(String url) {
		System.setProperty("webdriver.chrome.driver", "C:/chromium/chromedriver-win64/chromedriver.exe");

		System.out.println("Fire up chrome browser for Kmart.");
		WebDriver driver = new ChromeDriver();

		sleep(2);

		driver.get(url);
		driver.manage().window().maximize();

		sleep(4);

		// First name
		WebElement firstName = driver.findElement(By.id("first-name"));
		firstName.sendKeys("Bharathkumar");

		// Last name
		WebElement lastName = driver.findElement(By.id("last-name"));
		lastName.sendKeys("CP");

		// Email
		WebElement email = driver.findElement(By.id("email"));
		email.sendKeys("bharath707kmarttest@gmail.com");

		// Password (keep weak if you want validation failure)
		WebElement password = driver.findElement(By.id("password"));
		password.sendKeys("12345");

		// Click Continue button
		WebElement continueButton = driver.findElement(
			By.xpath("//button[@type='submit' and contains(.,'Continue')]")
		);
		continueButton.click();

		sleep(3);

		// Screenshot
		File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		File destinationFile = new File("kmart_registration_page.png");

		try {
			Files.copy(screenshot, destinationFile);
			System.out.println("Kmart screenshot saved at: " + destinationFile.getAbsolutePath());
		} catch (IOException e) {
			e.printStackTrace();
		}

		sleep(2);

		driver.close();
	}
	
	public static void target_registration_page(String url) {
		// Step 1: Locate chrome driver folder in the local drive.
		System.setProperty("webdriver.chrome.driver", "C:/chromium/chromedriver-win64/chromedriver.exe");

		// Step 2: Use above chrome driver to open up a chromium browser.
		System.out.println("Fire up chrome browser for Target.");
		WebDriver driver = new ChromeDriver();

		System.out.println("Driver info: " + driver);

		sleep(2);

		// Load webpage
		driver.get(url);
		driver.manage().window().maximize();

		// Wait for page to load
		sleep(4);

		// Step 1 in Target flow: click "Create Account"
		WebElement createAccountStartButton = driver.findElement(By.id("btn-join"));
		createAccountStartButton.click();

		// Wait for registration form to open
		sleep(4);

		// Fill registration form
		WebElement firstName = driver.findElement(By.id("first-name"));
		firstName.sendKeys("Bharathkumar");

		WebElement lastName = driver.findElement(By.id("last-name"));
		lastName.sendKeys("CP");

		WebElement mobileNumber = driver.findElement(By.id("mobile-number"));
		mobileNumber.sendKeys("0412345678");

		WebElement email = driver.findElement(By.id("signup-email"));
		email.sendKeys("bharath707targettest@gmail.com");

		// Intentionally weak password so account should not proceed successfully
		WebElement password = driver.findElement(By.id("signup-password"));
		password.sendKeys("12345");

		// Try clicking Join Now
		WebElement joinNowButton = driver.findElement(By.id("btn-signup"));
		joinNowButton.click();

		// Wait for validation / error display
		sleep(3);

		// Take screenshot
		File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		File destinationFile = new File("target_registration_page.png");

		try {
			Files.copy(screenshot, destinationFile);
			System.out.println("Target screenshot saved at: " + destinationFile.getAbsolutePath());
		} catch (IOException e) {
			e.printStackTrace();
		}

		sleep(2);

		// Close browser
		driver.close();
	}
}
