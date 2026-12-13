package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {

	public HomePage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy (xpath = "//span[normalize-space()='My Account']")
	WebElement txt_myAccount;
	
	@FindBy (xpath= "//a[normalize-space()='Register']")
	WebElement txt_register;
	
	public void clickAccount() {
		txt_myAccount.click();
	}
	public void clickRegister() {
		txt_register.click();
	}

}
