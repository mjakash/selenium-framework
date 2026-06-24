package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {

	protected WebDriver driver;

	@BeforeMethod
	public void setup() {

		driver = new ChromeDriver();

		driver.manage().window().maximize();

//		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.get("https://testautomationpractice.blogspot.com/");
	}

	@AfterMethod
	public void tearDown() throws InterruptedException {
		Thread.sleep(7000);
		if (null != driver) {
			driver.quit();
		}
	}
}