package genericLibraries;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import io.github.bonigarcia.wdm.WebDriverManager;

/*
 In this file we are creating a BaseClass in which we are writing the code for opening and closing the browser as for every test case,
 we have to open and close the browser every time.
 We are going to extend this BaseClass in every Test case so that it automatically opens the browser before running the test case
 and closes the browser after it. This is done using the BeforeMethod and AfterMethod Assertions. 
 */

public class BaseClass {

	public WebDriver driver;
	public ReadingDataPropertyFile readProperty = new ReadingDataPropertyFile();
	public WebDriverUtilities utilities = new WebDriverUtilities();

	@BeforeMethod
	public void openApp() throws FileNotFoundException, IOException {

		WebDriverManager.chromedriver().setup();  // ✅ Correct way to setup
		driver = new ChromeDriver();

		driver.manage().window().maximize();
		driver.get(readProperty.getData("url"));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}

	@AfterMethod
	public void closeApp() {
		if (driver != null)
			driver.quit();
	}
}
