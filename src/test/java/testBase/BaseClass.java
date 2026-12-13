package testBase;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
// import java.nio.file.StandardCopyOption;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Properties;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

// import com.google.common.io.Files;

public class BaseClass {
	public WebDriver driver;
	public Properties p;
	
	@BeforeMethod
	public void setup() throws IOException, InterruptedException {
		p = new Properties();
		FileReader fp = new FileReader("./src//test//resources//config.properties");
		p.load(fp);
		String browser = System.getProperty("browser")!=null ? System.getProperty("browser") : p.getProperty("browser"); 
		switch(browser.toLowerCase()) {
		case "chrome": ChromeOptions chromeOptions = new ChromeOptions();
//					   chromeOptions.addArguments("--headless=new");
					   chromeOptions.setAcceptInsecureCerts(true);
					   driver = new ChromeDriver(chromeOptions);
					   break;
		case "edge"  : EdgeOptions edgeOptions = new EdgeOptions();
					   edgeOptions.addArguments("--headless=new");
					   driver = new EdgeDriver(edgeOptions);
					   break;
		case "firefox": FirefoxOptions firefoxOptions = new FirefoxOptions();
						firefoxOptions.addArguments("--headless=new");
		   				driver = new FirefoxDriver(firefoxOptions);
		   				break;
		}		
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get(p.getProperty("url"));
		Thread.sleep(5000);
	}
	
	@AfterMethod
	public void tearDown() {
		if(driver!=null) {
			driver.quit();
		}
	}	
	
	public void takeScreenshot(String testName) {
		TakesScreenshot ts = (TakesScreenshot) driver;
		File sf = ts.getScreenshotAs(OutputType.FILE);
		LocalDateTime currentDateTime = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMddHH_mmss");
        String date = currentDateTime.format(formatter);
        System.out.println("Current Timestamp: " + currentDateTime.format(formatter));
		File tf = new File(System.getProperty("user.dir") + "//screenshots//" + testName + "_" + date + ".png");
		sf.renameTo(tf);
//		Files.copy(sf.toPath(), tf.toPath(), StandardCopyOption.REPLACE_EXISTING);
	}

}
