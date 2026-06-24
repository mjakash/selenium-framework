package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import base.BasePage;

public class LoginPage extends BasePage {

	@FindBy(name = "username")
	private WebElement usernameField;

	@FindBy(name = "password")
	private WebElement passwordField;

	@FindBy(xpath = "//button[@type='submit']")
	private WebElement loginButton;

	public LoginPage(WebDriver driver) {
		super(driver);
		PageFactory.initElements(driver, this);
	}

	public void enterUsername(String username) {

		waitForVisibility(driver, usernameField);

		usernameField.sendKeys(username);
	}

	public void enterPassword(String password) {

		passwordField.sendKeys(password);
	}

	public void clickLogin() {

		loginButton.click();
	}

	public void login(String username, String password) {

		enterUsername(username);
		enterPassword(password);
		clickLogin();
	}
}