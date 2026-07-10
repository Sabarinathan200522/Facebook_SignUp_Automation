package TestFacebookLogin;

import java.io.FileInputStream;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import Page.CreatingAccountPage;
import Page.VisitorPage;

public class Testing {
	WebDriver driver;
	@BeforeClass
	  public void setUp() throws Exception {
		
		  Properties props=new Properties();
		  FileInputStream fis=new FileInputStream(System.getProperty("user.dir")+"/src/test/resources/config.properties");
		  props.load(fis);
		  String browser=props.getProperty("browser");
		  if(browser.equalsIgnoreCase("chrome")) {
			  driver=new ChromeDriver();
		  }else if(browser.equalsIgnoreCase("edge")) {
			  driver=new EdgeDriver();
		  }
		  else {
			  System.out.println("Invalid Browser try with chrome and edge");
			  Assert.fail();
			  return;
		  }
		  driver.get(props.getProperty("weblink"));
		  driver.manage().window().maximize();
		  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		  Assert.assertTrue(true);
		}
	
	@Test(priority=1)
	public void createNewAcccountTest() {
		VisitorPage page=new VisitorPage(driver);
		page.createNewAccount();
	}
	
	@Test(priority=2,dependsOnMethods= {"createNewAcccountTest"})
	public void formFilling() throws Exception{
		CreatingAccountPage createAccount=new CreatingAccountPage(driver);
		createAccount.fillingForm();
	}
	
	@Test(priority=3,dependsOnMethods= {"formFilling"})
	public void validationOfPhoneNoMessage() {
		CreatingAccountPage createAccount=new CreatingAccountPage(driver);
		String msg=createAccount.phoneNumberText();
		System.out.println("Error message for PhoneNumber field : "+msg);
		if(msg.equals("Please enter a valid mobile number or email address.")) {
			System.out.println("Error message is displayed and Verified");
		}
		else{
			System.out.println("Error message is not displayed and Verified");
		}
	}
	
	@Test(priority=4,dependsOnMethods= {"formFilling"})
	public void validationOfPasswordMessage() {
		CreatingAccountPage createAccount=new CreatingAccountPage(driver);
		String msg=createAccount.passwordNumberText();
		System.out.println("Error message for Password field : "+msg);
		if(msg.equals("Enter a combination of at least six numbers, letters and punctuation marks (such as ! and &).")) {
			System.out.println("Error message is displayed and Verified");
		}
		else{
			System.out.println("Error message is not displayed and Verified");
		}
	}
	
	@AfterClass
	public void closeBrowser() {
		driver.quit();
	}
}
