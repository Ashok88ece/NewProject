package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import testBase.BaseClass;

public class LoginPage extends BasePage {
	
	
	public LoginPage(WebDriver driver) {
		
		super(driver);
		
	}
	
	@FindBy(id="user-name")
	WebElement txtuserName;
	
	@FindBy(id="password")
	WebElement txtpassword;
	
	@FindBy(id="login-button")
	WebElement loginbtn;
	
	@FindBy(xpath="//div[normalize-space()='Sauce Labs Backpack']")
	WebElement productName1;
	
	@FindBy(xpath="//*[@id='add-to-cart-sauce-labs-backpack']")
	WebElement addtoCartbtn;
	
	//Actions
	
	public void setEmail(String email) {
		
		txtuserName.sendKeys(email);
	}
	
	public void setPwd(String password) {
		txtpassword.sendKeys(password);
	}
	
	public void login() {
		loginbtn.click();
	}
	
	public void getproductname() {
		
		String productname = productName1.getText();
		System.out.println("First Product Name is:"+productname);
		
	}
	
	public void clickaddtocart() {
		addtoCartbtn.click();
	}
	
	public void getbuttonname() {
		String btnname = addtoCartbtn.getText();
		System.out.println("Button Name have to be changed as Remove:"+btnname);
	}
	
	public void clickproductname() {
		
		productName1.click();
	}
	

}
