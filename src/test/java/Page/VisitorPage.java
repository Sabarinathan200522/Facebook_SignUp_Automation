package Page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class VisitorPage {
	WebDriver driver;
	public VisitorPage(WebDriver driver){
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	@FindBy(xpath="//*[@id=\"login_form\"]/div/div[1]/div/div[5]/div/a/div") WebElement createAccount;
	public void createNewAccount() {
		createAccount.click();
	}
}
