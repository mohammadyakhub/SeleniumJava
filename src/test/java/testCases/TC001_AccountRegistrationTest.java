package testCases;

// import org.openqa.selenium.WebDriver;s
//import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.RegistrationPage;
import testBase.BaseClass;

public class TC001_AccountRegistrationTest extends BaseClass{
		
		@Test(priority=1)
		public void registrationTest() 
		{
		HomePage hp = new HomePage(driver);
		hp.clickAccount();
		hp.clickRegister();
		RegistrationPage rp = new RegistrationPage(driver);
		rp.setFirstName("Mohammad");
		rp.setLastName("Yakhub");
		rp.setTelephone("1234567890");
		rp.setEmail("md.yakhubpasha786@gmail.com");
		rp.setPassword("test@123");
		rp.setConfirmPassword("test@123");
		rp.chkPolicy();
//		rp.clickButton();
//		Assert.assertEquals(false, null);
		}
}
