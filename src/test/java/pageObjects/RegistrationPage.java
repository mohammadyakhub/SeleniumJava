package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class RegistrationPage extends BasePage{

	public RegistrationPage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy (xpath = "//input[@id='input-firstname']")
	WebElement txt_firstName;
	
	@FindBy (xpath = "//input[@id='input-lastname']")
	WebElement txt_lastName;
	
	@FindBy (xpath = "//input[@id='input-email']")
	WebElement txt_email;
	
	@FindBy (xpath = "//input[@id='input-telephone']")
	WebElement txt_telephone;
	
	@FindBy (xpath = "//input[@id='input-password']")
	WebElement txt_password;
	
	@FindBy (xpath = "//input[@id='input-confirm']")
	WebElement txt_confirmPassword;
	
	@FindBy (xpath = "//input[@name='agree']")
	WebElement chk_policy;
	
	@FindBy (xpath = "//button[normalize-space()='Continue']")
	WebElement btn_continue;
 
	public void setFirstName(String firstName)	{
		txt_firstName.sendKeys(firstName);
	}
	
	public void setLastName(String lastName) {
		txt_lastName.sendKeys(lastName);
	}
	public void setEmail(String email) {
		txt_email.sendKeys(email);
	}
	public void setTelephone(String telephone) {
		txt_telephone.sendKeys(telephone);
	}
	public void setPassword(String password) {
		txt_password.sendKeys(password);
	}
	public void setConfirmPassword(String password) {
		txt_confirmPassword.sendKeys(password);
	}
	public void chkPolicy() {
		chk_policy.click();
	}
	public void clickButton() {
		btn_continue.click();
	}
}
