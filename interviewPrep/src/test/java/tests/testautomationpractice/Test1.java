package tests.testautomationpractice;

import java.io.File;
import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import io.restassured.RestAssured;
import io.restassured.response.Response;

public class Test1 extends BaseTest {
	@Test
	public void FirstTest() {
		driver.findElement(By.id("name")).sendKeys("Akash");
		driver.findElement(By.id("email")).sendKeys("akash@gmail.com");
		driver.findElement(By.id("phone")).sendKeys("7003224762");
		driver.findElement(By.id("textarea")).sendKeys("Vill:-Doperia, Dentia, North 24 Parganas");
		driver.findElement(By.id("male")).click();
		List<WebElement> dayCheckBox = driver
				.findElements(By.xpath("//div[@class='form-group']//input[@type='checkbox']"));
		for (WebElement checkBox : dayCheckBox) {
			checkBox.click();
		}
		WebElement cntSel = driver.findElement(By.id("country"));
		Select country = new Select(cntSel);
		country.selectByValue("india");

		WebElement colSel = driver.findElement(By.id("colors"));
		Select colors = new Select(colSel);
		colors.selectByIndex(6);

		WebElement sortSel = driver.findElement(By.id("animals"));
		Select sortedList = new Select(sortSel);
		sortedList.selectByValue("zebra");

		driver.findElement(By.id("datepicker")).sendKeys("11/24/2026" + Keys.ENTER);
		driver.findElement(By.id("txtDate")).sendKeys("15/06/2026" + Keys.ENTER);

		driver.findElement(By.id("start-date")).sendKeys("06/11/1998");

		driver.findElement(By.id("end-date"))
				.sendKeys(LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
		driver.findElement(By.className("submit-btn")).click();
		System.out.println(driver.findElement(By.id("result")).getText());
	}

	@Test
	public void SecondTest() {
		driver.findElement(By.className("start")).click();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(By.className("stop"))));
		driver.findElement(By.className("stop")).click();

		driver.findElement(By.id("alertBtn")).click();
		System.out.println(driver.switchTo().alert().getText());
		driver.switchTo().alert().accept();

		driver.findElement(By.id("confirmBtn")).click();
		System.out.println(driver.switchTo().alert().getText());
		driver.switchTo().alert().accept();

		driver.findElement(By.id("promptBtn")).click();
		System.out.println(driver.switchTo().alert().getText());
		driver.switchTo().alert().sendKeys("Manirujjaman Akash");
		driver.switchTo().alert().accept();
		System.out.println(driver.findElement(By.id("demo")).getText());

		String parentWindow = driver.getWindowHandle();
		driver.findElement(By.cssSelector("#HTML4 button")).click();
		Set<String> windows = driver.getWindowHandles();
		Iterator<String> it = windows.iterator();
		while (it.hasNext()) {
			driver.switchTo().window(it.next());
			System.out.println(driver.getTitle());
		}
		driver.close();
		driver.switchTo().window(parentWindow);

		driver.findElement(By.id("PopUp")).click();

		Set<String> windows2 = driver.getWindowHandles();
		Iterator<String> it2 = windows2.iterator();
		while (it2.hasNext()) {
			driver.switchTo().window(it2.next());
			System.out.println(driver.getTitle());
		}

		driver.switchTo().window(parentWindow);
	}

	@Test
	public void ThirdTest() {
		WebElement pointMe = driver.findElement(By.className("dropbtn"));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true)", pointMe);
		Actions action = new Actions(driver);
		action.moveToElement(pointMe).click().build().perform();
		List<WebElement> pntMe = driver.findElements(By.cssSelector(".dropdown-content a"));
		for (WebElement a : pntMe) {
			System.out.println(a.getText());
		}

		WebElement dblClk = driver.findElement(By.xpath("//button[text()='Copy Text']"));
		Actions a2 = new Actions(driver);
		a2.doubleClick(dblClk).build().perform();
		System.out.println(driver.findElement(By.id("field2")).getText());
	}

	@Test
	public void FourthTest() {
		WebElement drag = driver.findElement(By.id("draggable"));
		WebElement drop = driver.findElement(By.id("droppable"));
		Actions action = new Actions(driver);
		action.dragAndDrop(drag, drop).build().perform();
		System.out.println(driver.findElement(By.id("droppable")).getText());
	}

	@Test
	public void FifthTest() {

		List<WebElement> headers = driver.findElements(By.cssSelector("#headers th"));

		int cpuIndex = -1;
		int netIndex = -1;
		int memIndex = -1;
		int diskIndex = -1;

		for (int i = 0; i < headers.size(); i++) {
			if (headers.get(i).getText().equalsIgnoreCase("Memory (MB)"))
				memIndex = i;
			else if (headers.get(i).getText().equalsIgnoreCase("Network (Mbps)"))
				netIndex = i;
			else if (headers.get(i).getText().equalsIgnoreCase("CPU (%)"))
				cpuIndex = i;
			else if (headers.get(i).getText().equalsIgnoreCase("Disk (MB/s)"))
				diskIndex = i;
		}

		String expectedChromeCPU = driver.findElement(By.className("chrome-cpu")).getText();
		String expectedChromeNet = driver.findElement(By.className("chrome-network")).getText();
		String expectedFireMem = driver.findElement(By.className("firefox-memory")).getText();
		String expectedFireDisk = driver.findElement(By.className("firefox-disk")).getText();

		String actualChromeCPU = driver
				.findElement(By.xpath("//td[text()='Chrome']//following-sibling::td[" + cpuIndex + "]")).getText();
		String actualChromeNet = driver
				.findElement(By.xpath("//td[text()='Chrome']//following-sibling::td[" + netIndex + "]")).getText();
		String actualFireMem = driver
				.findElement(By.xpath("//td[text()='Firefox']//following-sibling::td[" + memIndex + "]")).getText();
		String actualFireDisk = driver
				.findElement(By.xpath("//td[text()='Firefox']//following-sibling::td[" + diskIndex + "]")).getText();

		Assert.assertEquals(actualChromeCPU, expectedChromeCPU, "Wrong CPU%");
		Assert.assertEquals(actualChromeNet, expectedChromeNet, "Wrong NetSpeed");
		Assert.assertEquals(actualFireMem, expectedFireMem, "Wrong Memory");
		Assert.assertEquals(actualFireDisk, expectedFireDisk, "Wrong Disk Usage");
	}

	@Test
	public void SixthTest() {
		List<WebElement> pages = driver.findElements(By.cssSelector(".pagination li a"));
		for (WebElement p : pages) {
			p.click();
			List<WebElement> cBox = driver.findElements(By.cssSelector("#productTable tbody input"));
			for (WebElement b : cBox) {
				b.click();
			}
		}
	}

	@Test
	public void SeventhTest() {
		List<WebElement> mobLab = driver.findElements(By.cssSelector("#mobiles label"));
		mobLab.forEach(s -> System.out.println(s.getText()));

		List<WebElement> lapLink = driver.findElements(By.cssSelector("#laptops a"));
		for (WebElement lap : lapLink) {
			String url = lap.getAttribute("href");
			System.out.println(validLink(url));
		}

		List<WebElement> brokLink = driver.findElements(By.cssSelector("#broken-links a"));
		for (WebElement brok : brokLink) {
			String url = brok.getAttribute("href");
			System.out.println(validLink(url));
		}
	}

	@Test
	public void EightTest() {
		File file = new File("/Users/shazam/Downloads/6605085083.pdf");
		String absPath = file.getAbsolutePath();

		File file2 = new File("/Users/shazam/Downloads/srahaman.pdf");
		String absPath2 = file2.getAbsolutePath();

		WebElement fileUpload = driver.findElement(By.id("singleFileInput"));
		fileUpload.sendKeys(absPath);

		driver.findElement(By.cssSelector("#singleFileForm button")).click();
		System.out.println(driver.findElement(By.id("singleFileStatus")).getText());

		String multiUp = absPath + "\n" + absPath2;

		WebElement multiUpload = driver.findElement(By.id("multipleFilesInput"));
		multiUpload.sendKeys(multiUp);

		driver.findElement(By.cssSelector("#multipleFilesForm button")).click();
		System.out.println(driver.findElement(By.id("multipleFilesStatus")).getText());

	}

	private boolean validLink(String url) {
		try {
			Response res = RestAssured.get(url);
			if (res.getStatusCode() >= 400)
				return false;
			return true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}

}
