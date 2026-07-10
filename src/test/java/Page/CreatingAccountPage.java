package Page;

import java.io.FileInputStream;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Data.ExcelUtils;

public class CreatingAccountPage{
	WebDriver driver;
	Properties props=new Properties();
	ExcelUtils excel=new ExcelUtils();
	public CreatingAccountPage(WebDriver driver){
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	public WebElement findDay() throws Exception {
	    FileInputStream fis=new FileInputStream(System.getProperty("user.dir")+"/src/test/resources/config.properties");
	    props.load(fis);
		String date=excel.getCellData(props.getProperty("filename"), 1, 2);
		return driver.findElement(By.xpath("//div[text()='"+date+"']"));
	}
	
	public WebElement findMonth() throws Exception {
	    FileInputStream fis=new FileInputStream(System.getProperty("user.dir")+"/src/test/resources/config.properties");
	    props.load(fis);
		String month=excel.getCellData(props.getProperty("filename"), 1, 3);
		return driver.findElement(By.xpath("//div[text()='"+month+"']"));
	}
	
	public WebElement findYear() throws Exception {
	    FileInputStream fis=new FileInputStream(System.getProperty("user.dir")+"/src/test/resources/config.properties");
	    props.load(fis);
		String year=excel.getCellData(props.getProperty("filename"), 1, 4);
		return driver.findElement(By.xpath("//div[text()='"+year+"']"));
	}
	
	public WebElement findGender() throws Exception {
	    FileInputStream fis=new FileInputStream(System.getProperty("user.dir")+"/src/test/resources/config.properties");
	    props.load(fis);
		String gender=excel.getCellData(props.getProperty("filename"), 1, 5);
		return driver.findElement(By.xpath("//div[text()='"+gender+"']"));
	}
	
	@FindBy(xpath="//*[@id=\"_R_1cl2p4jikacppb6amH1_\"]") WebElement firstName;
	@FindBy(xpath="//*[@id=\"_R_1kl2p4jikacppb6amH1_\"]") WebElement lastName;
	@FindBy(xpath="//div[@id='_r_3_']/div") WebElement dayClick;
	@FindBy(xpath="//div[@id='_r_9_']/div") WebElement monthClick;
	@FindBy(xpath="//div[@id='_r_f_']/div") WebElement yearClick;
	@FindBy(xpath="//*[@id=\"_R_mad6p4jikacppb6amH2_\"]/div") WebElement genderClick;
	@FindBy(xpath="//input[@id=\"_R_6ad8p4jikacppb6amH1_\"]") WebElement phoneNo;
	@FindBy(xpath="//span[text()='Submit']/ancestor::div[@class='x3nfvp2 x1n2onr6 xh8yej3']") WebElement submit;
	@FindBy(xpath="//*[@id=\"_R_6ad8p4jikacppb6am_\"]/div/div[2]/span") WebElement phoneNoMsg;
	@FindBy(xpath="//*[@id=\"_R_clap4jikacppb6am_\"]/div/div[2]/span") WebElement passwordNoMsg;
	
	public void fillingForm() throws Exception {
		firstName.sendKeys(excel.getCellData("Data.xlsx", 1, 0));
		lastName.sendKeys(excel.getCellData("Data.xlsx", 1, 1));
		dayClick.click();
		findDay().click();
		monthClick.click();
		findMonth().click();
		yearClick.click();
		findYear().click();
		genderClick.click();
		findGender().click();
		phoneNo.sendKeys(excel.getCellData("Data.xlsx", 1, 6));
		submit.click();
		submit.click();
	}
	
	
	public String phoneNumberText() {
		return phoneNoMsg.getText();
	}
	
	
	public String passwordNumberText() {
		return passwordNoMsg.getText();
	}
}